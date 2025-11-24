package com.magneto.mutant_detector.controller;

import com.magneto.mutant_detector.dto.DnaRequest;
import com.magneto.mutant_detector.dto.StatsResponse;
import com.magneto.mutant_detector.service.MutantService;
import com.magneto.mutant_detector.service.StatsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Tag(name = "Mutant Detector", description = "API para detección de mutantes basado en secuencias de ADN")
public class MutantController {

    private final MutantService mutantService;
    private final StatsService statsService;

    @PostMapping("/mutant")
    @Operation(summary = "Verificar si un ADN es mutante",
            description = "Recibe una secuencia de ADN y determina si pertenece a un mutante. " +
                    "Un humano es mutante si encuentra más de una secuencia de cuatro letras iguales.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Es mutante",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "No es mutante (es humano)",
                    content = @Content),
            @ApiResponse(responseCode = "400", description = "ADN inválido",
                    content = @Content)
    })
    public ResponseEntity<Void> checkMutant(@Valid @RequestBody DnaRequest request) {
        // Validar que sea una matriz cuadrada y tenga caracteres válidos
        if (!isValidDnaFormat(request.getDna())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        try {
            boolean isMutant = mutantService.isMutant(request.getDna());

            if (isMutant) {
                return ResponseEntity.ok().build();
            } else {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/stats")
    @Operation(summary = "Obtener estadísticas",
            description = "Retorna las estadísticas de las verificaciones de ADN: " +
                    "cantidad de mutantes, humanos y el ratio")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estadísticas obtenidas correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = StatsResponse.class)))
    })
    public ResponseEntity<StatsResponse> getStats() {
        StatsResponse stats = statsService.getStats();
        return ResponseEntity.ok(stats);
    }

    private boolean isValidDnaFormat(String[] dna) {
        int n = dna.length;

        for (String row : dna) {
            if (row == null) {
                return false;
            }

            if (row.length() != n) {
                return false;
            }

            if (!row.matches("[ATCG]+")) {
                return false;
            }
        }

        return true;
    }
}