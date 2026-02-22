package com.onlinecourse.courseregistration.Enrollment.Entity;

import java.time.LocalDate;

import com.onlinecourse.courseregistration.Course.Entity.CourseEntity;
import com.onlinecourse.courseregistration.User.Entity.UserEntity;

import jakarta.persistence.*;

@Entity
@Table(name = "enrollments")
public class EnrollmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private CourseEntity course;

    private LocalDate enrollmentDate;

    @Enumerated(EnumType.STRING)//a class that represents a group of constants
    private EnrollmentStatus status;

    public EnrollmentEntity() {}

    public EnrollmentEntity(UserEntity user, CourseEntity course,
                            LocalDate enrollmentDate, EnrollmentStatus status) {
        this.user = user;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    // getters & setters
    public Long getId() {
        return id;
    }

    public UserEntity getUser() {
        return user;
    }

    public CourseEntity getCourse() {
        return course;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public void setCourse(CourseEntity course) {
        this.course = course;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }
}
