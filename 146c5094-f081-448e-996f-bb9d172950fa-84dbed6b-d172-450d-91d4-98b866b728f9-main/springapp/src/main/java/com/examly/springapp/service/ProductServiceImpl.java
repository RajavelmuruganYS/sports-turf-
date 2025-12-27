package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepo productrepo;

    @Override
    public Product addProduct(Product product)
    {
        return productrepo.save(product);
    }
    @Override
    public List<Product> getAllProduct()
    {
        return productrepo.findAll();
    }
    @Override
    public Product getProductById(Long productId)
    {
        return productrepo.findById(productId).orElse(null);
    }
    @Override
    public Product updateProduct(long productId,Product newDetails)
    {
        if(!productrepo.existsById(productId))
        {
            return null;
        }
        Product exist=productrepo.findById(productId).orElse(null);
        if(exist!=null)
        {
            exist.setProductName(newDetails.getProductName());
            exist.setPrice(newDetails.getPrice());
            exist.setCategory(newDetails.getCategory());
            return productrepo.save(exist);
        }
        return null;
    }
    @Override
    public List<Product> getProductByName(String productname) {
       return productrepo.getProductByName(productname);
    }
    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
    return productrepo.getProductsByCategoryName(categoryName);
}

}
