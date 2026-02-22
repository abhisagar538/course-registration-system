package com.onlinecourse.courseregistration.Course.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import com.onlinecourse.courseregistration.Course.Entity.CourseEntity;
import com.onlinecourse.courseregistration.Course.Repository.CourseRepository;
import com.onlinecourse.courseregistration.Enrollment.Entity.EnrollmentStatus;
import com.onlinecourse.courseregistration.Enrollment.Repository.EnrollmentRepository;
import com.onlinecourse.courseregistration.User.Entity.UserEntity;
import com.onlinecourse.courseregistration.User.Entity.UserRole;
import com.onlinecourse.courseregistration.User.Repository.UserRepository;
// class here is a builder its going to perform actions 
@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    // Create Course (with instructor validation)
    @Override
    public CourseEntity createCourse(CourseEntity course, Long instructorId) {

        UserEntity instructor = userRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        if (instructor.getRole() != UserRole.INSTRUCTOR) {
            throw new RuntimeException("User is not an instructor");
        }

        course.setInstructor(instructor);

        return courseRepository.save(course);
    }

    //Get Course By ID
    @Override
    public CourseEntity getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    // Update Course (Only Instructor Who Created It)
    @Override
    public CourseEntity updateCourse(Long id, CourseEntity courseDetails, Long instructorId) {

        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (!course.getInstructor().getId().equals(instructorId)) {
            throw new RuntimeException("You cannot update this course");
        }

        course.setTitle(courseDetails.getTitle());
        course.setDescription(courseDetails.getDescription());
        course.setPrice(courseDetails.getPrice());
        course.setImageUrl(courseDetails.getImageUrl());

        return courseRepository.save(course);
    }

    @Override
    @Transactional /* it sends the data in the form of a protective layer if the data is sent successfully then 
    it commits the changes or else the entire data is lost */
    public void deleteCourse(Long id, Long instructorId) {

        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (!course.getInstructor().getId().equals(instructorId)) {
            throw new RuntimeException("You cannot delete this course");
        }

	        boolean hasActiveStudents =
	                enrollmentRepository.existsByCourse_IdAndStatus(
	                        id,
	                        EnrollmentStatus.ENROLLED
	                );

        if (hasActiveStudents) {
            throw new RuntimeException("Students are currently enrolled. Cannot delete.");
        }
        enrollmentRepository.deleteByCourse_Id(id);
 
        courseRepository.delete(course);
    }
    
    //Get All Courses (For Students / Admin)
    @Override
    public List<CourseEntity> getAllCourses() {
        return courseRepository.findAll();
    }

    // Search Courses By Title
    @Override
    public List<CourseEntity> searchCourses(String title) {
        return courseRepository.findByTitleContainingIgnoreCase(title);
    }

    // Get Courses By Instructor
    @Override
    public List<CourseEntity> getCoursesByInstructor(Long instructorId) {

        UserEntity instructor = userRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        return courseRepository.findByInstructor(instructor);
    }
}
