package com.examly.springapp.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.User;

@Repository
public interface UserRepo extends JpaRepository<User,Long>{
    @Query("select u from User u where u.role= :role")
     public List<User> getUserByRole(@Param("role")String role);
     @Query("select u from User u where u.username= :username and u.role= :role")
    public List<User> getUserByUserNameAndRole(@Param("username")String username,@Param("role")String role);
}