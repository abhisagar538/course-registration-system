package com.onlinecourse.courseregistration;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.onlinecourse.courseregistration.Course.Entity.CourseEntity;
import com.onlinecourse.courseregistration.Course.Service.CourseService;
import com.onlinecourse.courseregistration.Enrollment.Entity.EnrollmentEntity;
import com.onlinecourse.courseregistration.Enrollment.Service.EnrollmentService;

@SpringBootTest
@Transactional
class CourseregistrationApplicationTests {

    @Autowired
    private CourseService courseService;

    @Autowired
    private EnrollmentService enrollmentService;

    @Test
    void contextLoads() {
        assertTrue(true);
    }

    @Test
    void getAllCoursesTest() {
        List<CourseEntity> courses = courseService.getAllCourses();
        assertNotNull(courses);
    }

    @Test
    void createCourseTest() {

        int beforeSize = courseService.getAllCourses().size();

        CourseEntity course = new CourseEntity();
        course.setTitle("JUnit Safe Course");
        course.setDescription("learn how to test using junit test course");
        course.setPrice(999.0);

        CourseEntity saved = courseService.createCourse(course, 1L);

        assertNotNull(saved.getId());

        int afterSize = courseService.getAllCourses().size();

        assertEquals(beforeSize + 1, afterSize);
    }

    @Test
    void enrollUserTest() {

        
        EnrollmentEntity enrollment = enrollmentService.enrollUser(3L, 1L);

        assertNotNull(enrollment.getId());
        assertEquals("ENROLLED", enrollment.getStatus().toString());
    }
}