package com.dit.hua.repository;

import com.dit.hua.model.StudentPosition;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentPositionRepository extends JpaRepository<StudentPosition, Long> {
    List<StudentPosition> findByUsernameOrderByIdDesc(String username);
}
