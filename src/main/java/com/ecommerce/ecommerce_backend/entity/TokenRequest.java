package com.ecommerce.ecommerce_backend.entity;


import lombok.Data;
import lombok.NoArgsConstructor;

    @Data
    @NoArgsConstructor
    public class TokenRequest {

        private String userId;
        private String email;
        private String role;


    }

