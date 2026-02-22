package com.onlinecourse.courseregistration.Enrollment.Service;

import java.util.List;

import com.onlinecourse.courseregistration.Enrollment.Entity.EnrollmentEntity;

public interface EnrollmentService {
    EnrollmentEntity enrollUser(Long userId, Long courseId);

    void cancelEnrollment(Long enrollmentId);
    
    List<EnrollmentEntity> getEnrollmentsByUser(Long userId); 
    
    List<EnrollmentEntity> getEnrollmentsByCourse(Long courseId);

}
