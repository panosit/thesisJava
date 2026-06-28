package com.dit.hua;

import com.dit.hua.model.CovidCase;
import com.dit.hua.model.Lecture;
import com.dit.hua.model.StudentPosition;
import com.dit.hua.model.UserAccount;
import com.dit.hua.repository.CovidCaseRepository;
import com.dit.hua.repository.LectureRepository;
import com.dit.hua.repository.StudentPositionRepository;
import com.dit.hua.repository.UserAccountRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class HuaCovidTrackerApplication {
    public static void main(String[] args) {
        SpringApplication.run(HuaCovidTrackerApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(UserAccountRepository users,
                               LectureRepository lectures,
                               StudentPositionRepository positions,
                               CovidCaseRepository covidCases,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            UserAccount admin = users.save(new UserAccount("admin", "Administrator", "ADMIN", passwordEncoder.encode("admin")));
            UserAccount student = users.save(new UserAccount("it2024001", "Demo Student", "USER", passwordEncoder.encode("student")));

            List<Lecture> seededLectures = lectures.saveAll(List.of(
                    new Lecture("Distributed Systems", "Dr. Papadopoulos", "Required", LocalDate.now(), LocalTime.of(9, 0), LocalTime.of(11, 0), "A1"),
                    new Lecture("Data Mining", "Dr. Nikolaou", "Elective", LocalDate.now(), LocalTime.of(12, 0), LocalTime.of(14, 0), "B2"),
                    new Lecture("Software Engineering", "Dr. Georgiou", "Required", LocalDate.now().plusDays(1), LocalTime.of(10, 0), LocalTime.of(12, 0), "C3")
            ));

            positions.save(new StudentPosition(student.getUsername(), seededLectures.get(0).getId(), "12"));
            covidCases.save(new CovidCase(admin.getUsername(), LocalDate.now().minusDays(3)));
        };
    }
}
