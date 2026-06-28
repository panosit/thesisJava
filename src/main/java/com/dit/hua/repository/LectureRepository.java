package com.dit.hua.repository;

import com.dit.hua.model.Lecture;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LectureRepository extends JpaRepository<Lecture, Long> {
    List<Lecture> findByDateOrderByStartingHour(LocalDate date);
}
