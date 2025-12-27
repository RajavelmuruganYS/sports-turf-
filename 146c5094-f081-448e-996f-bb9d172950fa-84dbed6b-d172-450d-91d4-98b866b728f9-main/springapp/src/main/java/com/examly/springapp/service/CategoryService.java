package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;


public interface CategoryService {

  
    public Category createCategory(Category category);
   
    public List<Category> getAllCategory();
   
    public Category getCategoryById(Long categoryId);
   
    public Category updateCategory(Long categoryId,Category newdetails);
    
    public Boolean deleteCategory(Long categoryId);
    
    public Page<Category> paginatedSorted(int pageNumber,int pageSize);

}
