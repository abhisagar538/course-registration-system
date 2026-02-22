package com.onlinecourse.courseregistration.User.Service;

import java.util.List;

import com.onlinecourse.courseregistration.User.Entity.UserEntity;

public interface UserService {//interface builds contract that makes other classes follow

    UserEntity registerUser(UserEntity user);

    UserEntity getUserById(Long Id);
    
    UserEntity login(String email, String password);
    

    List<UserEntity> getAllUsers();

    

}
