package com.magneto.mutant_detector.service;

import com.magneto.mutant_detector.model.DnaRecord;
import com.magneto.mutant_detector.repository.DnaRecordRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class MutantServiceTest {

    @Autowired
    private MutantService mutantService;

    @Autowired
    private DnaRecordRepository dnaRecordRepository;

    @Test
    void testIsMutant_SavesToDatabase() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATGT",
                "AGAAGG",
                "CCCCTA",
                "TCACTG"
        };

        boolean result = mutantService.isMutant(dna);

        assertTrue(result);
        assertEquals(1, dnaRecordRepository.count());
    }

    @Test
    void testIsMutant_DoesNotDuplicate() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATGT",
                "AGAAGG",
                "CCCCTA",
                "TCACTG"
        };

        mutantService.isMutant(dna);
        mutantService.isMutant(dna); // Segunda llamada con mismo ADN

        assertEquals(1, dnaRecordRepository.count());
    }

    @Test
    void testIsMutant_ReturnsFromCache() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATGT",
                "AGAAGG",
                "CCCCTA",
                "TCACTG"
        };

        boolean firstCall = mutantService.isMutant(dna);
        boolean secondCall = mutantService.isMutant(dna);

        assertEquals(firstCall, secondCall);
    }

    @Test
    void testIsHuman_SavesCorrectly() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATTT",
                "AGACGG",
                "GCGTCA",
                "TCACTG"
        };

        boolean result = mutantService.isMutant(dna);

        assertFalse(result);
        assertEquals(1, dnaRecordRepository.count());

        DnaRecord record = dnaRecordRepository.findAll().get(0);
        assertFalse(record.getIsMutant());
    }

    @Test
    void testMultipleDifferentDnas() {
        String[] dna1 = {"ATGCGA","CAGTGC","TTATGT","AGAAGG","CCCCTA","TCACTG"};
        String[] dna2 = {"ATGCGA","CAGTGC","TTATTT","AGACGG","GCGTCA","TCACTG"};

        mutantService.isMutant(dna1);
        mutantService.isMutant(dna2);

        assertEquals(2, dnaRecordRepository.count());
    }
}
