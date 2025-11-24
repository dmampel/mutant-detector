package com.magneto.mutant_detector.detector;

public class MutantDetector {

    private static final int SEQUENCE_LENGTH = 4;

    public boolean isMutant(String[] dna) {
        if (!isValidDna(dna)) {
            return false;
        }

        int n = dna.length;
        int sequencesFound = 0;

        // Buscar secuencias horizontales
        for (int i = 0; i < n && sequencesFound <= 1; i++) {
            sequencesFound += countSequencesInLine(dna[i]);
        }

        if (sequencesFound > 1) return true;

        // Buscar secuencias verticales
        for (int col = 0; col < n && sequencesFound <= 1; col++) {
            StringBuilder column = new StringBuilder();
            for (int row = 0; row < n; row++) {
                column.append(dna[row].charAt(col));
            }
            sequencesFound += countSequencesInLine(column.toString());
        }

        if (sequencesFound > 1) return true;

        // Buscar secuencias diagonales descendentes (↘)
        // Diagonales que empiezan en la primera fila
        for (int col = 0; col <= n - SEQUENCE_LENGTH && sequencesFound <= 1; col++) {
            StringBuilder diagonal = new StringBuilder();
            for (int i = 0; i + col < n && i < n; i++) {
                diagonal.append(dna[i].charAt(i + col));
            }
            if (diagonal.length() >= SEQUENCE_LENGTH) {
                sequencesFound += countSequencesInLine(diagonal.toString());
            }
        }

        // Diagonales que empiezan en la primera columna (excepto [0,0])
        for (int row = 1; row <= n - SEQUENCE_LENGTH && sequencesFound <= 1; row++) {
            StringBuilder diagonal = new StringBuilder();
            for (int i = 0; row + i < n && i < n; i++) {
                diagonal.append(dna[row + i].charAt(i));
            }
            if (diagonal.length() >= SEQUENCE_LENGTH) {
                sequencesFound += countSequencesInLine(diagonal.toString());
            }
        }

        if (sequencesFound > 1) return true;

        // Buscar secuencias diagonales descendentes invertidas (↙)
        // Diagonales que empiezan en la primera fila
        for (int col = SEQUENCE_LENGTH - 1; col < n && sequencesFound <= 1; col++) {
            StringBuilder diagonal = new StringBuilder();
            for (int i = 0; col - i >= 0 && i < n; i++) {
                diagonal.append(dna[i].charAt(col - i));
            }
            if (diagonal.length() >= SEQUENCE_LENGTH) {
                sequencesFound += countSequencesInLine(diagonal.toString());
            }
        }

        // Diagonales que empiezan en la última columna
        for (int row = 1; row <= n - SEQUENCE_LENGTH && sequencesFound <= 1; row++) {
            StringBuilder diagonal = new StringBuilder();
            for (int i = 0; row + i < n && n - 1 - i >= 0; i++) {
                diagonal.append(dna[row + i].charAt(n - 1 - i));
            }
            if (diagonal.length() >= SEQUENCE_LENGTH) {
                sequencesFound += countSequencesInLine(diagonal.toString());
            }
        }

        return sequencesFound > 1;
    }

    private boolean isValidDna(String[] dna) {
        if (dna == null || dna.length == 0) {
            return false;
        }

        int n = dna.length;
        for (String row : dna) {
            if (row == null || row.length() != n) {
                return false;
            }
            if (!row.matches("[ATCG]+")) {
                return false;
            }
        }
        return true;
    }

    private int countSequencesInLine(String line) {
        int count = 0;
        int consecutive = 1;

        for (int i = 1; i < line.length(); i++) {
            if (line.charAt(i) == line.charAt(i - 1)) {
                consecutive++;
                if (consecutive == SEQUENCE_LENGTH) {
                    count++;
                    consecutive = 1; // Reiniciar para evitar contar overlaps
                }
            } else {
                consecutive = 1;
            }
        }
        return count;
    }
}