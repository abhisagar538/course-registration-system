package com.onlinecourse.courseregistration.Enrollment.Repository;
import com.onlinecourse.courseregistration.Enrollment.Entity.EnrollmentEntity;
import com.onlinecourse.courseregistration.Enrollment.Entity.EnrollmentStatus;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EnrollmentRepository extends JpaRepository<EnrollmentEntity, Long> {
    List<EnrollmentEntity> findByUserId(Long userId);
    
    List<EnrollmentEntity> findByCourseId(Long courseId);
    boolean existsByCourse_IdAndStatus(Long courseId, EnrollmentStatus status);
    void deleteByCourse_Id(Long courseId);

    

    
}
