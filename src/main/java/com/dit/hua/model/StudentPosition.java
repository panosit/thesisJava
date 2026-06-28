package com.dit.hua.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class StudentPosition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String username;

    @NotNull
    private Long lectureId;

    @NotBlank
    private String positionNumber;

    protected StudentPosition() {
    }

    public StudentPosition(String username, Long lectureId, String positionNumber) {
        this.username = username;
        this.lectureId = lectureId;
        this.positionNumber = positionNumber;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public Long getLectureId() {
        return lectureId;
    }

    public String getPositionNumber() {
        return positionNumber;
    }
}
