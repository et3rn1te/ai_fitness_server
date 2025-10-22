package org.example.ai_fitness_server.core.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.auth.repository.InvalidTokenRepository;
import org.example.ai_fitness_server.auth.service.JwtService;
import org.example.ai_fitness_server.user.service.UserDetailsServiceImpl;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;
    private final InvalidTokenRepository invalidTokenRepository;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        // 1. Get the Authorization header
        final String authHeader = request.getHeader("Authorization");

        // 2. Check if it's a valid Bearer token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response); // Pass to the next filter
            return;
        }

        // 3. Extract the token
        final String jwt = authHeader.substring(7); // "Bearer ".length()

        // 4. *** NEW: Check if token is on the deny-list ***
        boolean isTokenInvalidated;
        try {
            isTokenInvalidated = invalidTokenRepository.existsByToken(jwt);
        } catch (Exception e) {
            // Handle potential DB connection issues gracefully
            logger.error("Error checking token invalidation status", e);
            filterChain.doFilter(request, response);
            return;
        }

        if (isTokenInvalidated) {
            logger.warn("Attempt to use a logged-out token (invalidated).");
            filterChain.doFilter(request, response);
            return;
        }

        try {
            // 5. Extract the username (email) from the token
            final String userEmail = jwtService.extractUsername(jwt);

            // 6. Check if user is already authenticated
            if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                // 7. Load user details from the database
                UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

                // 8. Validate the token
                if (jwtService.isTokenValid(jwt, userDetails)) {
                    // 9. Create an authentication token
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            userDetails,
                            null, // Credentials are null for JWT
                            userDetails.getAuthorities()
                    );
                    authToken.setDetails(
                            new WebAuthenticationDetailsSource().buildDetails(request)
                    );

                    // 10. Set the authentication in the SecurityContext
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        } catch (Exception e) {
            // Token is invalid (expired, wrong signature, etc.)
            // We just let the request proceed without authentication.
            // The SecurityConfig will then block access if the endpoint is protected.
            logger.warn("JWT Token processing failed: " + e.getMessage());
        }

        // 11. Pass the request to the next filter
        filterChain.doFilter(request, response);
    }
}

