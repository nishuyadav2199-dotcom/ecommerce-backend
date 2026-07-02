package com.ecommerce.ecommerce_backend.controller;

import com.ecommerce.ecommerce_backend.dto.ApiResponse;
import com.ecommerce.ecommerce_backend.entity.Product;
import com.ecommerce.ecommerce_backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;


    @GetMapping("/test")
    public ResponseEntity<ApiResponse<String>> test() {

        ApiResponse<String> response = ApiResponse.<String>builder()
                .status("ok")
                .statusCode(HttpStatus.OK.value())
                .message("API working successfully")
                .data("Its working")
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Product>> save(
            @RequestBody Product product) {

        Product savedProduct = service.save(product);

        ApiResponse<Product> response = ApiResponse.<Product>builder()
                .status("ok")
                .statusCode(HttpStatus.OK.value())
                .message("Product saved successfully")
                .data(savedProduct)
                .build();

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Product>> update(
            @PathVariable Long id,
            @RequestBody Product product) {

        Product updatedProduct = service.update(id, product);

        ApiResponse<Product> response = ApiResponse.<Product>builder()
                .status("success")
                .statusCode(HttpStatus.OK.value())
                .message("Product updated successfully")
                .data(updatedProduct)
                .build();

        return ResponseEntity.ok(response);
    }


        @DeleteMapping("/delete/{id}")
        public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
            service.deleteById(id);
            return ResponseEntity.ok(
                    ApiResponse.<Void>builder()
                            .status("success")
                            .statusCode(200)
                            .message("Product deleted successfully")
                            .build());
        }
    }
