package com.onlinecourse.courseregistration.User.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onlinecourse.courseregistration.User.Entity.UserEntity;
import com.onlinecourse.courseregistration.User.Entity.UserRole;
import com.onlinecourse.courseregistration.User.Repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserEntity registerUser(UserEntity user) {
    	if (user.getRole() == null) {
            user.setRole(UserRole.STUDENT); // default
        }
        return userRepository.save(user);
    }
    
    @Override
    public UserEntity login(String email, String password) {
    	UserEntity user = userRepository.findByEmail(email);
    	if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }

    

    @Override
    public UserEntity getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }
}
