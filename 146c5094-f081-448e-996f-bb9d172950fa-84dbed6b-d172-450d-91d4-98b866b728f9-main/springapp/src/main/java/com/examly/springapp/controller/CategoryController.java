package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CategoryController {
    @Autowired
    CategoryService categoryservice;
    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@Valid @RequestBody Category category)
    {
      try {
        Category created=categoryservice.createCategory(category);
        return new ResponseEntity<>(created,HttpStatus.CREATED);
      } catch (Exception e) {
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
      }
    }
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategory()
    { 
  
        List<Category> created=categoryservice.getAllCategory();
        if(!created.isEmpty())
        {
        return new ResponseEntity<>(created,HttpStatus.OK);
        }
    
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
      }
    
    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long categoryId)
    {
        Category id=categoryservice.getCategoryById(categoryId);
        if(id!=null)
        {
            return new ResponseEntity<>(id,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @PutMapping("/categories/{categoryId}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long categoryId,@RequestBody Category category)
    {
        Category updated=categoryservice.updateCategory(categoryId,category);
        if(updated!=null)
        {
            return new ResponseEntity<>(updated,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

    }
    @DeleteMapping("/categories/{categoryId}")
    public ResponseEntity<Boolean> deleteCategory(@PathVariable Long categoryId)
    {
        Boolean result=categoryservice.deleteCategory(categoryId);
        if(result)
        {
            return new ResponseEntity<>(true,HttpStatus.OK);

        }
        return new ResponseEntity<>(false,HttpStatus.INTERNAL_SERVER_ERROR);
}
@GetMapping("/categories/page/{page}/{size}")
public ResponseEntity<Page<Category>> paginatedSorted(@PathVariable int page,@PathVariable int size)
{
  
  Page<Category> pageble=categoryservice.paginatedSorted(page,size);
      return new ResponseEntity<>(pageble,HttpStatus.OK);
 
}

}
