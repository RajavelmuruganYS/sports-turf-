package com.examly.springapp.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long>{

    @Query("SELECT p FROM Product p WHERE p.category.categoryName = :categoryName")
    public List<Product> getProductsByCategoryName(@Param("categoryName") String categoryName);

    @Query("select p from Product p where p.productName= :productname")
    public List<Product> getProductByName(@Param("productname")String productname);
}
