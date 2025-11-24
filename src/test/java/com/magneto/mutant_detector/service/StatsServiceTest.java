package com.magneto.mutant_detector.service;

import com.magneto.mutant_detector.dto.StatsResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class StatsServiceTest {

    @Autowired
    private StatsService statsService;

    @Autowired
    private MutantService mutantService;

    @Test
    void testGetStats_EmptyDatabase() {
        StatsResponse stats = statsService.getStats();

        assertEquals(0, stats.getCount_mutant_dna());
        assertEquals(0, stats.getCount_human_dna());
        assertEquals(0.0, stats.getRatio());
    }

    @Test
    void testGetStats_WithMutants() {
        String[] mutantDna = {"ATGCGA","CAGTGC","TTATGT","AGAAGG","CCCCTA","TCACTG"};
        mutantService.isMutant(mutantDna);

        StatsResponse stats = statsService.getStats();

        assertEquals(1, stats.getCount_mutant_dna());
        assertEquals(0, stats.getCount_human_dna());
    }

    @Test
    void testGetStats_WithHumans() {
        String[] humanDna = {"ATGCGA","CAGTGC","TTATTT","AGACGG","GCGTCA","TCACTG"};
        mutantService.isMutant(humanDna);

        StatsResponse stats = statsService.getStats();

        assertEquals(0, stats.getCount_mutant_dna());
        assertEquals(1, stats.getCount_human_dna());
    }

    @Test
    void testGetStats_WithBoth() {
        String[] mutantDna = {"ATGCGA","CAGTGC","TTATGT","AGAAGG","CCCCTA","TCACTG"};
        String[] humanDna = {"ATGCGA","CAGTGC","TTATTT","AGACGG","GCGTCA","TCACTG"};

        mutantService.isMutant(mutantDna);
        mutantService.isMutant(humanDna);

        StatsResponse stats = statsService.getStats();

        assertEquals(1, stats.getCount_mutant_dna());
        assertEquals(1, stats.getCount_human_dna());
        assertEquals(1.0, stats.getRatio(), 0.01);
    }

    @Test
    void testGetStats_CorrectRatio() {
        String[] mutant1 = {"ATGCGA","CAGTGC","TTATGT","AGAAGG","CCCCTA","TCACTG"};
        String[] mutant2 = {"AAAACGA","CAGTGC","TTATGT","AGAAGG","CCCCTA","TCACTG"};
        String[] human1 = {"ATGCGA","CAGTGC","TTATTT","AGACGG","GCGTCA","TCACTG"};

        mutantService.isMutant(mutant1);
        mutantService.isMutant(mutant2);
        mutantService.isMutant(human1);

        StatsResponse stats = statsService.getStats();

        assertEquals(2, stats.getCount_mutant_dna());
        assertEquals(1, stats.getCount_human_dna());
        assertEquals(2.0, stats.getRatio(), 0.01);
    }

    @Test
    void testGetStats_ZeroHumansRatio() {
        String[] mutantDna = {"ATGCGA","CAGTGC","TTATGT","AGAAGG","CCCCTA","TCACTG"};
        mutantService.isMutant(mutantDna);

        StatsResponse stats = statsService.getStats();

        assertEquals(0.0, stats.getRatio());
    }
}