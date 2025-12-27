package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.User;

public interface UserService {


    public User addUser(User user);
    public List<User> getAllUser();
    public User getByUserId(Long id);
    public User updateUser(Long id,User newDetails);
    public Boolean deleteUser(Long id);
    public List<User> getUserByRole(String role);
    public List<User> getUserByUserNameAndRole(String username,String role);


}
