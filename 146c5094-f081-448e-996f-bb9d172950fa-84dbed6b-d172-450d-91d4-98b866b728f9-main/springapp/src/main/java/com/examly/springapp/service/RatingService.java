package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Rating;

public interface RatingService {

    public Rating addRating(Rating rating);

    public List<Rating> getAllRating();

    public Rating findByRatingId(Long id);
    

    
}
