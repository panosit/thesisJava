package com.dit.hua.repository;

import com.dit.hua.model.CovidCase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CovidCaseRepository extends JpaRepository<CovidCase, Long> {
}
