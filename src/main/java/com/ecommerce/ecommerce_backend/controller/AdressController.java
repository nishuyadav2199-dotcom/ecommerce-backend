package com.ecommerce.ecommerce_backend.controller;


import com.ecommerce.ecommerce_backend.dto.ApiResponse;
import com.ecommerce.ecommerce_backend.entity.Address;
import com.ecommerce.ecommerce_backend.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/addresses")
public class AdressController {

    @Autowired
    private AddressService addressService;
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Address>> saveAddress(
            @RequestBody Address address,
            Authentication authentication) {

        System.out.println("===== ADDRESS CONTROLLER =====");
        System.out.println("Authentication = " + authentication);
        System.out.println("Authentication Name = " + authentication.getName());

        Long userId = Long.parseLong(authentication.getName());

        System.out.println("UserId = " + userId);

        Address savedAddress = addressService.save(address, userId);

        ApiResponse<Address> response = ApiResponse.<Address>builder()
                .status("success")
                .statusCode(HttpStatus.OK.value())
                .message("Address saved successfully")
                .data(savedAddress)
                .build();

        return ResponseEntity.ok(response);
    }
}
