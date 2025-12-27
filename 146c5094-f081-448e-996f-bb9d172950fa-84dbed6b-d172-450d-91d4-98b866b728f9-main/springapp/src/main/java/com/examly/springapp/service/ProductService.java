package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.examly.springapp.model.Product;

public interface ProductService {


    public Product addProduct(Product product);
  
    public List<Product> getAllProduct();
   
    public Product getProductById(Long productId);
   
    public Product updateProduct(long productId,Product newDetails);
    public List<Product> getProductsByCategoryName(String categoryName);

    public List<Product> getProductByName(String productname);
}
