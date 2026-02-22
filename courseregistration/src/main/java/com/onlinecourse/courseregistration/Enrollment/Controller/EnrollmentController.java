package com.onlinecourse.courseregistration.Enrollment.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.onlinecourse.courseregistration.Enrollment.Entity.EnrollmentEntity;
import com.onlinecourse.courseregistration.Enrollment.Service.EnrollmentService;



@RestController
@RequestMapping("/api/enrollments")
@CrossOrigin(origins = "*")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/enroll/{userId}/{courseId}")
    public EnrollmentEntity enrollUser(@PathVariable Long userId, @PathVariable Long courseId){
        
        return enrollmentService.enrollUser(userId, courseId);
    }

    @GetMapping("/user/{userId}")
    public List<EnrollmentEntity> getEnrollmentsByUser(@PathVariable Long userId) {
        return enrollmentService.getEnrollmentsByUser(userId);
    }
    
    @GetMapping("/course/{courseId}")
    public List<EnrollmentEntity> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return enrollmentService.getEnrollmentsByCourse(courseId);
    }


    
    @PutMapping("/cancel/{enrollmentId}")
    public void cancelEnrollment(@PathVariable Long enrollmentId){
        enrollmentService.cancelEnrollment(enrollmentId);
    }
    
    
    
    
}
