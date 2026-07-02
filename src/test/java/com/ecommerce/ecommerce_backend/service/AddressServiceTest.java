package com.ecommerce.ecommerce_backend.service;

import com.ecommerce.ecommerce_backend.entity.Address;
import com.ecommerce.ecommerce_backend.entity.User;
import com.ecommerce.ecommerce_backend.repository.AddressRepository;
import com.ecommerce.ecommerce_backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AddressServiceTest {

    @Mock
    private AddressRepository addressRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AddressService addressService;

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

        verify(userRepository, times(1))
                .findById(userId);

        verify(addressRepository, times(1))
                .save(address);
    }

    @Test
    void saveAddressUserNotFound() {

        // Given
        Long userId = 1L;

        Address address = new Address();

        when(userRepository.findById(userId))
                .thenReturn(Optional.empty());

        // When + Then
        RuntimeException exception =
                assertThrows(RuntimeException.class,
                        () -> addressService.save(address, userId));

        assertEquals("User not found",
                exception.getMessage());

        verify(addressRepository, never())
                .save(any(Address.class));
    }
}