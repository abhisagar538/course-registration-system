package com.onlinecourse.courseregistration.Course.Entity;



import com.onlinecourse.courseregistration.User.Entity.UserEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity//makes it a entity so that the class can be mapped to a table
@Table(name="courses")//assigns a table named courses to the entity
public class CourseEntity {
    @Id// assigns id as primary key
    @GeneratedValue(strategy=GenerationType.IDENTITY)//auto assigns id values
    private Long id;

    @NotBlank(message="Course title cannot be blank")
    @Size(min=10, max=100, message="Course title must be between 10 and 100 characters")
    private String title;
    
    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private UserEntity instructor;


    @NotBlank(message="Course description cannot be blank")
    @Size(min=10, max=500, message="Course description must be between 10 and 500 characters")
    private String description;

    @NotNull(message="course price cannot be null")
    private Double price;

    private String imageUrl;
    
    private double rating;
    
    private String duration;

    public CourseEntity() {
    }
    //Parameterized constructor
    public CourseEntity(Long id, UserEntity instructor, String title, String description, Double price, String imageUrl, Double rating, String duration) {
        this.id = id;
        this.instructor=instructor;
        this.title = title;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.duration = duration;
    }
   //setters and getters
    public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserEntity getInstructor() {
		return instructor;
	}

	public void setInstructor(UserEntity instructor) {
		this.instructor = instructor;
	}

	public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }


}
