package com.onlinecourse.courseregistration.User.Entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity //makes it a jpa entity such that this class will be mapped to a table
@Table(name="users")//maps to a table named users
public class UserEntity {
    @Id//primary key 
    @GeneratedValue(strategy=jakarta.persistence.GenerationType.IDENTITY)//autogeneration of id 
    private Long id;
    
    @Enumerated(EnumType.STRING)
    private UserRole role;


    @NotBlank(message="Name is required")//it cannot be blank
    @Size(min=2, max=50, message="Name must be between 2 and 50 characters")
    private String name;

    @NotBlank(message="Email is required")
    @Email(message="Email should be valid")
    @Column(unique=true)
    private String email;

    @NotBlank(message="Password is required")
    @Size(min=6, message="Password must be at least 6 characters")
    private String password;

  

    public UserEntity() {
    }

    public UserEntity(String name, String email, String password, UserRole role) {//getter and setter methods
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

	public UserRole getRole() {
		return role;
	}

	public void setRole(UserRole role) {
		this.role = role;
	}
    
    

    

    
}
