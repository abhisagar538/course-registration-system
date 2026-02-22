package com.onlinecourse.courseregistration.Enrollment.Service;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.onlinecourse.courseregistration.Course.Entity.CourseEntity;
import com.onlinecourse.courseregistration.Course.Repository.CourseRepository;
import com.onlinecourse.courseregistration.Enrollment.Entity.EnrollmentEntity;
import com.onlinecourse.courseregistration.Enrollment.Entity.EnrollmentStatus;
import com.onlinecourse.courseregistration.Enrollment.Repository.EnrollmentRepository;
import com.onlinecourse.courseregistration.User.Entity.UserEntity;
import com.onlinecourse.courseregistration.User.Repository.UserRepository;
@Service
public class EnrollmentServiceimpl implements EnrollmentService{
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public EnrollmentEntity enrollUser(Long userId, Long courseId){
        UserEntity user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("user not found"));
        CourseEntity course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("course not found"));

        EnrollmentEntity enrollment = new EnrollmentEntity(
            user,
            course,
            LocalDate.now(),
            EnrollmentStatus.ENROLLED
        ); 
        
        return enrollmentRepository.save(enrollment);  
    }
    
    @Override
    public List<EnrollmentEntity> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    
    @Override
    public void cancelEnrollment(Long enrollmentId){
        EnrollmentEntity enrollment = enrollmentRepository.findById(enrollmentId).orElseThrow(() -> new RuntimeException("enrollment not found"));
        
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        enrollmentRepository.save(enrollment);

    }
    
    @Override
    public List<EnrollmentEntity> getEnrollmentsByUser(Long userId) {
        return enrollmentRepository.findByUserId(userId);
    }

}

    

