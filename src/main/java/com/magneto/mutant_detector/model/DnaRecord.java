package com.magneto.mutant_detector.model;

import jakarta.persistence.*;

@Entity
@Table(name = "dna_records")
public class DnaRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String dnaHash;

    @Column(nullable = false)
    private Boolean isMutant;

    @Column(columnDefinition = "TEXT")
    private String dnaSequence;

    public DnaRecord() {
    }

    public DnaRecord(String dnaHash, Boolean isMutant, String dnaSequence) {
        this.dnaHash = dnaHash;
        this.isMutant = isMutant;
        this.dnaSequence = dnaSequence;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDnaHash() {
        return dnaHash;
    }

    public void setDnaHash(String dnaHash) {
        this.dnaHash = dnaHash;
    }

    public Boolean getIsMutant() {
        return isMutant;
    }

    public void setIsMutant(Boolean isMutant) {
        this.isMutant = isMutant;
    }

    public String getDnaSequence() {
        return dnaSequence;
    }

    public void setDnaSequence(String dnaSequence) {
        this.dnaSequence = dnaSequence;
    }
}
