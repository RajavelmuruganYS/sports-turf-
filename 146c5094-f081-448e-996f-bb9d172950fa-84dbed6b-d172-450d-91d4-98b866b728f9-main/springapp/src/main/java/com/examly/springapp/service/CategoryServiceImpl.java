package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;
@Service
public class CategoryServiceImpl implements CategoryService {


         @Autowired
         CategoryRepo categoryrepo;

@Override
public Category createCategory(Category category) {
    return categoryrepo.save(category);
}
@Override
public List<Category> getAllCategory() {
    return categoryrepo.findAll();
}
@Override
public Category getCategoryById(Long categoryId) {
    return categoryrepo.findById(categoryId).orElse(null);
}
@Override
public Category updateCategory(Long categoryId, Category newdetails) {
    if(!categoryrepo.existsById(categoryId))
    {
        return null;
    }
    Category exist=categoryrepo.findById(categoryId).orElse(null);
    if(exist!=null)
    {
        exist.setCategoryName(newdetails.getCategoryName());
        return categoryrepo.save(exist);
    }
    return null;
}
@Override
public Boolean deleteCategory(Long categoryId) {
    
if(!categoryrepo.existsById(categoryId))
{
    return false;
}

categoryrepo.deleteById(categoryId);
return true;

}
@Override
public Page<Category> paginatedSorted(int page, int size) {
   Pageable pageable=PageRequest.of(page,size);
   return categoryrepo.findAll(pageable);
}
}