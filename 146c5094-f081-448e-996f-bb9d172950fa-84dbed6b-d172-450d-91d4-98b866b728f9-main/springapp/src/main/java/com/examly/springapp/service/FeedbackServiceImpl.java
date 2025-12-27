package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.repository.FeedbackRepo;

@Service

public class FeedbackServiceImpl implements FeedbackService {
    @Autowired
    FeedbackRepo feedbackrepo;

    @Override
    public Feedback addFeedback(Feedback feedback) {
       return feedbackrepo.save(feedback);

    }

    @Override
    public List<Feedback> getAllFeedbacks() {
     return feedbackrepo.findAll();
    }

    @Override
    public Feedback getFeedbackById(Long id) {
      return feedbackrepo.findById(id).orElse(null);
    }

    
}