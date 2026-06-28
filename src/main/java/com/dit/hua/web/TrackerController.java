package com.dit.hua.web;

import com.dit.hua.model.CovidCase;
import com.dit.hua.model.Lecture;
import com.dit.hua.model.StudentPosition;
import com.dit.hua.model.UserAccount;
import com.dit.hua.repository.CovidCaseRepository;
import com.dit.hua.repository.LectureRepository;
import com.dit.hua.repository.StudentPositionRepository;
import com.dit.hua.repository.UserAccountRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TrackerController {
    private final UserAccountRepository users;
    private final LectureRepository lectures;
    private final StudentPositionRepository positions;
    private final CovidCaseRepository covidCases;
    private final PasswordEncoder passwordEncoder;

    public TrackerController(UserAccountRepository users, LectureRepository lectures, StudentPositionRepository positions, CovidCaseRepository covidCases, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.lectures = lectures;
        this.positions = positions;
        this.covidCases = covidCases;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/me")
    public UserAccount me(Principal principal) {
        return users.findById(principal.getName()).orElseThrow();
    }

    @GetMapping("/dashboard")
    public Dashboard dashboard() {
        return new Dashboard(
                users.findAll(),
                lectures.findByDateOrderByStartingHour(LocalDate.now()),
                lectures.findAll(),
                positions.findAll(),
                covidCases.findAll()
        );
    }

    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public UserAccount addUser(@Valid @RequestBody UserRequest request) {
        return users.save(new UserAccount(request.username(), request.displayName(), request.role(), passwordEncoder.encode(request.password())));
    }

    @PostMapping("/lectures")
    @ResponseStatus(HttpStatus.CREATED)
    public Lecture addLecture(@Valid @RequestBody LectureRequest request) {
        return lectures.save(new Lecture(request.lesson(), request.professor(), request.lessonType(), request.date(), request.startingHour(), request.endingHour(), request.amphitheater()));
    }

    @PostMapping("/covid-cases")
    @ResponseStatus(HttpStatus.CREATED)
    public CovidCase addCovidCase(@Valid @RequestBody CovidCaseRequest request) {
        return covidCases.save(new CovidCase(request.username(), request.diagnosisDate()));
    }

    @PostMapping("/lectures/{lectureId}/positions")
    @ResponseStatus(HttpStatus.CREATED)
    public StudentPosition addPosition(@PathVariable Long lectureId, @Valid @RequestBody PositionRequest request) {
        if (!lectures.existsById(lectureId)) {
            throw new LectureNotFoundException();
        }
        return positions.save(new StudentPosition(request.username(), lectureId, request.positionNumber()));
    }

    public record Dashboard(List<UserAccount> users, List<Lecture> todayLectures, List<Lecture> lectures, List<StudentPosition> positions, List<CovidCase> covidCases) {
    }

    public record UserRequest(@NotBlank String username, @NotBlank String displayName, @NotBlank String role, @NotBlank String password) {
    }

    public record LectureRequest(@NotBlank String lesson, @NotBlank String professor, @NotBlank String lessonType, @NotNull LocalDate date, @NotNull LocalTime startingHour, @NotNull LocalTime endingHour, @NotBlank String amphitheater) {
    }

    public record CovidCaseRequest(@NotBlank String username, @NotNull LocalDate diagnosisDate) {
    }

    public record PositionRequest(@NotBlank String username, @NotBlank String positionNumber) {
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    private static class LectureNotFoundException extends RuntimeException {
    }
}
