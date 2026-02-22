package com.onlinecourse.courseregistration.User.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.onlinecourse.courseregistration.User.Entity.UserEntity;
import com.onlinecourse.courseregistration.User.Service.UserService;

import jakarta.validation.Valid;

@RestController // @Controller is used to RETURN HTML pages
//@RestController is used to RETURN DATA (JSON) to the frontend
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")//allows frontend to call backend
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserEntity registerUser(@Valid @RequestBody UserEntity user){
        return userService.registerUser(user);
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserEntity user) {

        UserEntity loggedUser = userService.login(
                user.getEmail(),
                user.getPassword()
        );

        if (loggedUser != null) {
            return ResponseEntity.ok(loggedUser);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email or password");
        }
    }


    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }



    @GetMapping
    public List<UserEntity> getAllUsers(){
        return userService.getAllUsers();
    }
    
}
