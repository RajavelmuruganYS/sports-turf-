package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Suggestion;

@Repository
public interface SuggestionRepo extends JpaRepository<Suggestion,Long>{

    
}
