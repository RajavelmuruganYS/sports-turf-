package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service

public class UserServiceImpl implements UserService {
      
    @Autowired
    UserRepo userrepo;
    
    @Override
    public User addUser(User user) {
       return userrepo.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userrepo.findAll();
    }

    @Override
    public User getByUserId(Long id) {
        return userrepo.findById(id).orElse(null);
    }

    @Override
    public User updateUser(Long id, User newDetails) {
     if(!userrepo.existsById(id))
     {
        return null;

     }
     User exist=userrepo.findById(id).orElse(null);
     if(exist!=null)
     {
        exist.setUsername(newDetails.getUsername());
        exist.setEmail(newDetails.getEmail());
        exist.setRole(newDetails.getRole());
        return userrepo.save(exist);
     }
     return null;
    }

    @Override
    public Boolean deleteUser(Long id) {
        if(!userrepo.existsById(id))
        {
           return false;
   
        }
        userrepo.deleteById(id);
        return true;
    }

    @Override
    public List<User> getUserByRole(String role) {
           return userrepo.getUserByRole(role);
    }

    @Override
    public List<User> getUserByUserNameAndRole(String username, String role) {
      return userrepo.getUserByUserNameAndRole(username, role);
    }
    
}
