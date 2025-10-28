package org.example.ai_fitness_server.user.service;

import lombok.RequiredArgsConstructor;
import org.example.ai_fitness_server.core.exception.*;
import org.example.ai_fitness_server.user.dto.*;
import org.example.ai_fitness_server.user.mapper.*;
import org.example.ai_fitness_server.user.model.*;
import org.example.ai_fitness_server.user.repository.*;
import org.example.ai_fitness_server.user.util.BMICalculator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WeightEntryService {

    private final WeightEntryRepository weightEntryRepository;
    private final UserRepository userRepository;
    private final WeightEntryMapper weightEntryMapper;

    /**
     * Create or update weight entry
     */
    @Transactional
    public WeightEntryResponse createOrUpdateEntry(Long userId, CreateWeightEntryRequest request) {
        // 1. Validate user exists
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        // 2. Validate height is set
        if (user.getHeight() == null) {
            throw new AppException(ErrorCode.HEIGHT_NOT_SET);
        }

        // 3. Calculate BMI
        BigDecimal bmi = BMICalculator.calculateBMI(request.getWeight(), user.getHeight());

        // 4. Check if entry exists for this date
        WeightEntry entry = weightEntryRepository
                .findByUser_IdAndRecordedDate(userId, request.getRecordedDate())
                .orElse(null);

        if (entry != null) {
            // UPDATE existing entry
            entry.setWeight(request.getWeight());
            entry.setBmi(bmi);
            entry.setNote(request.getNote());
        } else {
            // CREATE new entry
            entry = weightEntryMapper.toEntity(request);
            entry.setUser(user);
            entry.setBmi(bmi);
        }

        // 5. Save entry
        WeightEntry saved = weightEntryRepository.save(entry);

        // 6. Update user's current weight
        user.setCurrentWeight(request.getWeight());
        userRepository.save(user);

        return weightEntryMapper.toResponse(saved);
    }

    /**
     * Get all weight entries for user (with optional date range)
     */
    @Transactional(readOnly = true)
    public List<WeightEntryResponse> getEntries(Long userId, LocalDate from, LocalDate to) {
        List<WeightEntry> entries;

        if (from != null && to != null) {
            entries = weightEntryRepository
                    .findByUser_IdAndRecordedDateBetweenOrderByRecordedDateDesc(userId, from, to);
        } else {
            entries = weightEntryRepository.findByUser_IdOrderByRecordedDateDesc(userId);
        }

        return weightEntryMapper.toResponseList(entries);
    }

    /**
     * Get latest weight entry
     */
    @Transactional(readOnly = true)
    public WeightEntryResponse getLatestEntry(Long userId) {
        WeightEntry entry = weightEntryRepository
                .findFirstByUser_IdOrderByRecordedDateDesc(userId)
                .orElseThrow(() -> new AppException(ErrorCode.WEIGHT_ENTRY_NOT_FOUND));

        return weightEntryMapper.toResponse(entry);
    }

    /**
     * Delete weight entry (with ownership check)
     */
    @Transactional
    public void deleteEntry(Long entryId, Long userId) {
        WeightEntry entry = weightEntryRepository.findById(entryId)
                .orElseThrow(() -> new AppException(ErrorCode.WEIGHT_ENTRY_NOT_FOUND));

        // Check ownership using relationship
        if (!entry.getUser().getId().equals(userId)) {
            throw new AppException(ErrorCode.WEIGHT_ENTRY_DELETE_FORBIDDEN);
        }

        weightEntryRepository.delete(entry);
    }

    /**
     * Get chart data for specified period
     */
    @Transactional(readOnly = true)
    public ChartDataResponse getChartData(Long userId, String period) {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = calculateStartDate(period, endDate);

        List<WeightEntry> entries = weightEntryRepository
                .findByUser_IdAndRecordedDateBetweenOrderByRecordedDateDesc(userId, startDate, endDate);

        // Reverse to have chronological order for charts
        List<WeightEntry> chronological = entries.stream()
                .sorted((a, b) -> a.getRecordedDate().compareTo(b.getRecordedDate()))
                .collect(Collectors.toList());

        List<ChartDataResponse.DataPoint> weightData = chronological.stream()
                .map(e -> ChartDataResponse.DataPoint.builder()
                        .date(e.getRecordedDate())
                        .value(e.getWeight())
                        .build())
                .collect(Collectors.toList());

        List<ChartDataResponse.DataPoint> bmiData = chronological.stream()
                .map(e -> ChartDataResponse.DataPoint.builder()
                        .date(e.getRecordedDate())
                        .value(e.getBmi())
                        .build())
                .collect(Collectors.toList());

        return ChartDataResponse.builder()
                .weightData(weightData)
                .bmiData(bmiData)
                .build();
    }

    /**
     * Calculate start date based on period
     */
    private LocalDate calculateStartDate(String period, LocalDate endDate) {
        return switch (period.toLowerCase()) {
            case "week", "1w" -> endDate.minusWeeks(1);
            case "month", "1m" -> endDate.minusMonths(1);
            case "3months", "3m" -> endDate.minusMonths(3);
            case "year", "1y" -> endDate.minusYears(1);
            case "all" -> LocalDate.of(2000, 1, 1); // Arbitrary old date
            default -> throw new AppException(ErrorCode.INVALID_CHART_PERIOD);
        };
    }

    /**
     * Recalculate all BMI values for user (called when height changes)
     */
    @Transactional
    public void recalculateAllBMI(Long userId, BigDecimal newHeight) {
        List<WeightEntry> entries = weightEntryRepository.findByUser_IdOrderByRecordedDateDesc(userId);

        for (WeightEntry entry : entries) {
            BigDecimal newBmi = BMICalculator.calculateBMI(entry.getWeight(), newHeight);
            entry.setBmi(newBmi);
        }

        weightEntryRepository.saveAll(entries);
    }
}
