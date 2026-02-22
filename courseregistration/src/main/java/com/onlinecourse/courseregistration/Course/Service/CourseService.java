package com.onlinecourse.courseregistration.Course.Service;

import java.util.List;

import com.onlinecourse.courseregistration.Course.Entity.CourseEntity;
//interface tells the program what shld be done like a contractor 
public interface CourseService {

    CourseEntity createCourse(CourseEntity course,  Long instructorId);

    CourseEntity getCourseById(Long id);

    CourseEntity updateCourse(Long id, CourseEntity courseDetails, Long instructorId);

    void  deleteCourse(Long id, Long instructorId);

    List<CourseEntity> getAllCourses();

    List<CourseEntity> searchCourses(String title);
    
    List<CourseEntity> getCoursesByInstructor(Long instructorId);


}
