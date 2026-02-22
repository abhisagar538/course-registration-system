package com.onlinecourse.courseregistration.Course.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.onlinecourse.courseregistration.Course.Entity.CourseEntity;
import com.onlinecourse.courseregistration.User.Entity.UserEntity;
import com.onlinecourse.courseregistration.User.Entity.UserRole;
//jpa repo to perform crud operations better because allows pagination, sorting
public interface CourseRepository extends JpaRepository<CourseEntity, Long> {
    List<CourseEntity> findByTitleContainingIgnoreCase(String title);
    List<CourseEntity> findByInstructor(UserEntity instructor);

    
}
