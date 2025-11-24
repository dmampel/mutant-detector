package com.magneto.mutant_detector.service;

import com.magneto.mutant_detector.dto.StatsResponse;
import com.magneto.mutant_detector.repository.DnaRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StatsService {

    @Autowired
    private DnaRecordRepository dnaRecordRepository;

    public StatsResponse getStats() {
        long mutantCount = dnaRecordRepository.countByIsMutant(true);
        long humanCount = dnaRecordRepository.countByIsMutant(false);

        double ratio = humanCount > 0 ? (double) mutantCount / humanCount : 0.0;

        return new StatsResponse(mutantCount, humanCount, ratio);
    }
}
