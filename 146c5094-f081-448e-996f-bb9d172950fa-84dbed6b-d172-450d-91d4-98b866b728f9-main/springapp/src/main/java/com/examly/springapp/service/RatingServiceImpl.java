package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Rating;
import com.examly.springapp.repository.RatingRepo;

@Service

public class RatingServiceImpl implements RatingService{

    @Autowired
    RatingRepo ratingrepo;
    @Override
    public Rating addRating(Rating rating) {
       return ratingrepo.save(rating);
    }

    @Override
    public List<Rating> getAllRating() {
      return ratingrepo.findAll();
    }
    @Override
    public Rating findByRatingId(Long id) {
      return ratingrepo.findById(id).orElse(null);
    }
    

}
