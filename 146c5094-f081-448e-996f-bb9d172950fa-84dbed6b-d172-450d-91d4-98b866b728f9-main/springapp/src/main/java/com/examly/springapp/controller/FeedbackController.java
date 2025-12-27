package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.service.FeedbackService;

@RestController
@RequestMapping("/api/feedbacks")
public class FeedbackController {
    @Autowired
    FeedbackService feedbackservice;
    @PostMapping()
    public ResponseEntity<Feedback> addFeedback(@RequestBody Feedback feedback)
    { 
        try {
            Feedback created=feedbackservice.addFeedback(feedback);
            return new ResponseEntity<>(created,HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        

    }
    @GetMapping()
    public ResponseEntity<List<Feedback>> getAllFeedbacks()
    {
        List<Feedback> list=feedbackservice.getAllFeedbacks();
    if (!list.isEmpty()) {
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Feedback> getFeedbackById(@PathVariable Long id)
    {
        Feedback feedback=feedbackservice.getFeedbackById(id);
        if (feedback!=null) {
            return new ResponseEntity<>(feedback, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

}
    
    

