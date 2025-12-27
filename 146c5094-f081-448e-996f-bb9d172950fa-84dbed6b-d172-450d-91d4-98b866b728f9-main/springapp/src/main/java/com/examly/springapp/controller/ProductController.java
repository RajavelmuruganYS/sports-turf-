package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    ProductService productservice;
    @PostMapping("/products")
    public ResponseEntity<Product> addProduct(@RequestBody Product product)
    {
        try {
            Product created=productservice.addProduct(product);
            return new ResponseEntity<>(created,HttpStatus.CREATED);
            
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        
    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProduct()
    { 
        List<Product> allData =productservice.getAllProduct();
        if(!allData.isEmpty())
        {
            return new ResponseEntity<>(allData,HttpStatus.OK);
    
        }
             return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/products/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId)
    {
        Product exist=productservice.getProductById(productId);
        if(exist!=null)
        {
            return new ResponseEntity<>(exist,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PutMapping("/products/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId,@RequestBody Product product)
    {

        Product updated=productservice.updateProduct(productId,product);
        if(updated!=null)
        {
            return new ResponseEntity<>(updated,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping("/products/category/{categoryName}")
    public ResponseEntity<List<Product>> getProductsByCategoryName(
        @PathVariable String categoryName) {

    List<Product> list = productservice.getProductsByCategoryName(categoryName);

    if (!list.isEmpty()) {
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}

    @GetMapping("/products/name/{productname}")
    public ResponseEntity<?> getProductByName(@PathVariable String productname)
    {
        List<Product> namelist=productservice.getProductByName(productname);
          if (namelist == null || namelist.isEmpty()) {

        return new ResponseEntity<>("No products found with name: " + productname,HttpStatus.NOT_FOUND);
    }
        return new ResponseEntity<>(namelist,HttpStatus.OK);
    }
}

