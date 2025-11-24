package com.magneto.mutant_detector.detector;

import java.util.Set;

public class MutantDetector {

    private static final int SEQUENCE_LENGTH = 4;
    private static final Set<Character> VALID_BASES = Set.of('A', 'T', 'C', 'G');

    public boolean isMutant(String[] dna) {
        if (!isValidDna(dna)) {
            return false;
        }

        int n = dna.length;
        char[][] matrix = convertToMatrix(dna);
        int sequenceCount = 0;

        // Single pass con early termination
        for (int row = 0; row < n && sequenceCount <= 1; row++) {
            for (int col = 0; col < n && sequenceCount <= 1; col++) {
                char base = matrix[row][col];

                // Horizontal - con boundary checking
                if (col <= n - SEQUENCE_LENGTH) {
                    if (checkDirection(matrix, row, col, 0, 1, base)) {
                        sequenceCount++;
                        if (sequenceCount > 1) return true; // Early termination
                    }
                }

                // Vertical - con boundary checking
                if (row <= n - SEQUENCE_LENGTH) {
                    if (checkDirection(matrix, row, col, 1, 0, base)) {
                        sequenceCount++;
                        if (sequenceCount > 1) return true; // Early termination
                    }
                }

                // Diagonal descendente (\) - con boundary checking
                if (row <= n - SEQUENCE_LENGTH && col <= n - SEQUENCE_LENGTH) {
                    if (checkDirection(matrix, row, col, 1, 1, base)) {
                        sequenceCount++;
                        if (sequenceCount > 1) return true; // Early termination
                    }
                }

                // Diagonal ascendente (/) - con boundary checking
                if (row >= SEQUENCE_LENGTH - 1 && col <= n - SEQUENCE_LENGTH) {
                    if (checkDirection(matrix, row, col, -1, 1, base)) {
                        sequenceCount++;
                        if (sequenceCount > 1) return true; // Early termination
                    }
                }
            }
        }

        return sequenceCount > 1;
    }

    // Conversión eficiente a char[][] para acceso O(1)
    private char[][] convertToMatrix(String[] dna) {
        int n = dna.length;
        char[][] matrix = new char[n][n];
        for (int i = 0; i < n; i++) {
            matrix[i] = dna[i].toCharArray();
        }
        return matrix;
    }

    // Direct comparison sin estructuras auxiliares
    private boolean checkDirection(char[][] matrix, int row, int col,
                                   int rowDir, int colDir, char base) {
        for (int i = 1; i < SEQUENCE_LENGTH; i++) {
            if (matrix[row + i * rowDir][col + i * colDir] != base) {
                return false;
            }
        }
        return true;
    }

    // Validación con Set O(1)
    private boolean isValidDna(String[] dna) {
        if (dna == null || dna.length == 0) {
            return false;
        }

        int n = dna.length;
        if (n < SEQUENCE_LENGTH) {
            return false;
        }

        for (String row : dna) {
            if (row == null || row.length() != n) {
                return false;
            }

            // Validar caracteres con Set O(1)
            for (char c : row.toCharArray()) {
                if (!VALID_BASES.contains(c)) {
                    return false;
                }
            }
        }
        return true;
    }
}