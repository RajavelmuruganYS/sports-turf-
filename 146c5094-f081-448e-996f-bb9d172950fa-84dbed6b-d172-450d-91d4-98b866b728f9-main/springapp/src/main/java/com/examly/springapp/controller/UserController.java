package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserService userservice;
    @PostMapping()
    public ResponseEntity<User> addUser(@RequestBody User user)
    {
        try {
            User created=userservice.addUser(user);
            return new ResponseEntity<>(created,HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping()
    public ResponseEntity<List<User>> getAllUser()
    {
        List<User> list=userservice.getAllUser();
        if(!list.isEmpty())
        {
            return new ResponseEntity<>(list,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getByUserId(@PathVariable Long id)
    {
        User getid=userservice.getByUserId(id);
        if(getid!=null)
        {
            return new ResponseEntity<>(getid,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,@RequestBody User newDetails)
    {
        User updated=userservice.updateUser(id, newDetails);
        if(updated!=null)
        {
            return new ResponseEntity<>(updated,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteUser(@PathVariable Long id)
    {
        Boolean result=userservice.deleteUser(id);
        if(result)
        {
            return new ResponseEntity<>(true,HttpStatus.OK);

        }
        return new ResponseEntity<>(false,HttpStatus.NO_CONTENT);
    }
  @GetMapping("/role/{role}")
public ResponseEntity<?> getUserByRole(@PathVariable String role) {
    List<User> rolelist = userservice.getUserByRole(role);
    if (rolelist == null || rolelist.isEmpty()) {
        return new ResponseEntity<>("No users found with role: " + role,HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(rolelist, HttpStatus.OK);
}

    @GetMapping("/username/{username}/role/{role}")
    public ResponseEntity<List<User>> getUserByUserNameAndRole(@PathVariable String username,@PathVariable String role)
    {
        List<User> userrolelist=userservice.getUserByUserNameAndRole(username,role);
        if(!userrolelist.isEmpty())
        {
            return new ResponseEntity<>(userrolelist,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}

    
    

