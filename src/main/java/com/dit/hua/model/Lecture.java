package com.dit.hua.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Lecture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String lesson;

    @NotBlank
    private String professor;

    @NotBlank
    private String lessonType;

    @NotNull
    private LocalDate date;

    @NotNull
    private LocalTime startingHour;

    @NotNull
    private LocalTime endingHour;

    @NotBlank
    private String amphitheater;

    protected Lecture() {
    }

    public Lecture(String lesson, String professor, String lessonType, LocalDate date, LocalTime startingHour, LocalTime endingHour, String amphitheater) {
        this.lesson = lesson;
        this.professor = professor;
        this.lessonType = lessonType;
        this.date = date;
        this.startingHour = startingHour;
        this.endingHour = endingHour;
        this.amphitheater = amphitheater;
    }

    public Long getId() {
        return id;
    }

    public String getLesson() {
        return lesson;
    }

    public String getProfessor() {
        return professor;
    }

    public String getLessonType() {
        return lessonType;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartingHour() {
        return startingHour;
    }

    public LocalTime getEndingHour() {
        return endingHour;
    }

    public String getAmphitheater() {
        return amphitheater;
    }
}
