package com.ecommerce.service;

import com.ecommerce.dto.AddressDto;
import com.ecommerce.dto.UserProfileDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService {
    // Profile APIs
    UserProfileDto getProfile(Long userId);
    UserProfileDto updateProfile(Long userId, UserProfileDto dto);
    void changePassword(Long userId, String oldPassword, String newPassword);
    Long getUserIdByEmail(String email);

    // Address APIs
    AddressDto addAddress(Long userId, AddressDto addressDto);
    AddressDto updateAddress(Long addressId, AddressDto addressDto);
    void deleteAddress(Long addressId);

    // Admin Management APIs
    Page<UserProfileDto> getAllCustomers(Pageable pageable);
    void blockCustomer(Long userId);
    void unblockCustomer(Long userId);
}