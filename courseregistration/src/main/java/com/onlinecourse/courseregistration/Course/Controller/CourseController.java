package com.onlinecourse.courseregistration.Course.Controller;

import com.onlinecourse.courseregistration.Course.Service.CourseService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.onlinecourse.courseregistration.Course.Entity.CourseEntity;

@RestController//rest is for building apis and controller is for building websites
@RequestMapping("/api/courses") 
@CrossOrigin(origins = "*")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @PostMapping("/create/{instructorId}")
    public CourseEntity createCourse(@RequestBody CourseEntity course, @PathVariable Long instructorId) {
        return courseService.createCourse(course, instructorId);
    }
    
    @GetMapping()
    public List<CourseEntity> getAllCourses(){
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public CourseEntity getCourseById(@PathVariable Long id){
        return courseService.getCourseById(id);
    }

    @GetMapping("/search")
    public List<CourseEntity> searchCourses(@RequestParam String keyword){
        return courseService.searchCourses(keyword);
    }
    
    @GetMapping("/instructor/{instructorId}")
    public List<CourseEntity> getCoursesByInstructor(@PathVariable Long instructorId) {
        return courseService.getCoursesByInstructor(instructorId);
    }
    
    
    @PutMapping("/update/{courseId}/{instructorId}")
    public CourseEntity updateCourse(@PathVariable Long courseId,
                                     @RequestBody CourseEntity course,
                                     @PathVariable Long instructorId) {
        return courseService.updateCourse(courseId, course, instructorId);
    }


    
    @DeleteMapping("/delete/{courseId}/{instructorId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long courseId,
                               @PathVariable Long instructorId) {

    	try {
            courseService.deleteCourse(courseId, instructorId);
            return ResponseEntity.ok("Course deleted successfully");

        } catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body("Students are enrolled in this course. Cannot delete.");
        }
    }
    
    @PostMapping("/uploadImage")
    public String uploadCourseImage(@RequestParam("image") MultipartFile imageFile) throws IOException {
        if (imageFile.isEmpty()) {
            throw new RuntimeException("No file selected");
        }

        // Clean filename
        String fileName = StringUtils.cleanPath(imageFile.getOriginalFilename());

        // Save to src/main/resources/static/pictures
        Path uploadPath = Paths.get("src/main/resources/static/pictures");

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(fileName);
        Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Return URL relative to static folder
        return "../pictures/" + fileName;
    }


    
}
