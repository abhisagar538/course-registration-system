package com.onlinecourse.courseregistration.User.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.onlinecourse.courseregistration.User.Entity.UserEntity;
//jpaRepository provides methods like save(), findById(), findAll(), deleteById() crud operations etc.
public interface UserRepository extends JpaRepository<UserEntity, Long>{
    UserEntity findByEmail(String email);
    
}
