package com.magneto.mutant_detector.service;


import com.magneto.mutant_detector.detector.MutantDetector;
import com.magneto.mutant_detector.model.DnaRecord;
import com.magneto.mutant_detector.repository.DnaRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MutantService {

    private final DnaRecordRepository dnaRecordRepository;
    private final MutantDetector mutantDetector = new MutantDetector();

    public boolean isMutant(String[] dna) {
        String dnaHash = calculateDnaHash(dna);

        // Verificar si ya existe en la base de datos
        Optional<DnaRecord> existingRecord = dnaRecordRepository.findByDnaHash(dnaHash);
        if (existingRecord.isPresent()) {
            return existingRecord.get().getIsMutant();
        }

        // Si no existe, detectar y guardar
        boolean isMutant = mutantDetector.isMutant(dna);

        DnaRecord record = new DnaRecord(
                dnaHash,
                isMutant,
                Arrays.toString(dna)
        );

        dnaRecordRepository.save(record);

        return isMutant;
    }

    private String calculateDnaHash(String[] dna) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String dnaString = Arrays.toString(dna);
            byte[] hash = digest.digest(dnaString.getBytes(StandardCharsets.UTF_8));

            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error calculating DNA hash", e);
        }
    }
}
