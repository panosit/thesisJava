package com.dit.hua.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
public class CovidCase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String username;

    @NotNull
    private LocalDate diagnosisDate;

    protected CovidCase() {
    }

    public CovidCase(String username, LocalDate diagnosisDate) {
        this.username = username;
        this.diagnosisDate = diagnosisDate;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public LocalDate getDiagnosisDate() {
        return diagnosisDate;
    }
}
