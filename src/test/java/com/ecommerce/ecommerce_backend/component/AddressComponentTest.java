package com.ecommerce.ecommerce_backend.component;

import com.ecommerce.ecommerce_backend.entity.Address;
import com.ecommerce.ecommerce_backend.entity.User;
import com.ecommerce.ecommerce_backend.repository.AddressRepository;
import com.ecommerce.ecommerce_backend.repository.UserRepository;
import com.ecommerce.ecommerce_backend.service.AddressService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class AddressServiceComponentTest {

    @Autowired
    private AddressService addressService;

    @MockitoBean
    private UserRepository userRepository;

    @MockitoBean
    private AddressRepository addressRepository;

    @Test
    void saveAddressSuccess() {

        // Given
        Long userId = 1L;

        User user = new User();
        user.setId(1L);
        user.setUsername("nishayadav");

        Address address = new Address();
        address.setCity("Noida");

        when(userRepository.findById(userId))
                .thenReturn(Optional.of(user));

        when(addressRepository.save(address))
                .thenReturn(address);

        // When
        Address savedAddress =
                addressService.save(address, userId);

        // Then
        assertNotNull(savedAddress);
        assertEquals("Noida", savedAddress.getCity());
        assertEquals(user, savedAddress.getUser());
    }
}