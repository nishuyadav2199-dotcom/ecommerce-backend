package com.ecommerce.ecommerce_backend.service;


import com.ecommerce.ecommerce_backend.entity.Product;
import com.ecommerce.ecommerce_backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public Product save(Product product){
        return repo.save(product);
    }

    public void deleteById(Long id){
        repo.deleteById(id);
    }

    public Product update(Long id, Product product){
        product.setId(id);
        return repo.save(product);
    }

}
