package com.ecommerce.controller;

import com.ecommerce.dto.AddressDto;
import com.ecommerce.dto.UserProfileDto;
import com.ecommerce.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Helper to get userId from authentication
    private Long getUserId(Authentication authentication) {
        String email = authentication.getName();

        System.out.println("Logged in email = " + email);

        return customerService.getUserIdByEmail(email);
    }

    // ========== PROFILE APIs ==========

    @GetMapping("/profile")
    public ResponseEntity<UserProfileDto> getProfile(Authentication authentication) {
        Long userId = getUserId(authentication);
        return ResponseEntity.ok(customerService.getProfile(userId));
    }

    @PutMapping("/profile")
    public ResponseEntity<UserProfileDto> updateProfile(@Valid @RequestBody UserProfileDto dto,
                                                        Authentication authentication) {
        Long userId = getUserId(authentication);
        return ResponseEntity.ok(customerService.updateProfile(userId, dto));
    }

    @PostMapping("/profile/password")
    public ResponseEntity<?> changePassword(@RequestParam String oldPassword,
                                            @RequestParam String newPassword,
                                            Authentication authentication) {
        Long userId = getUserId(authentication);
        customerService.changePassword(userId, oldPassword, newPassword);
        return ResponseEntity.ok("Password updated successfully");
    }

    // ========== ADDRESS APIs ==========

    @PostMapping("/addresses")
    public ResponseEntity<AddressDto> addAddress(@Valid @RequestBody AddressDto dto,
                                                 Authentication authentication) {
        Long userId = getUserId(authentication);
        return ResponseEntity.ok(customerService.addAddress(userId, dto));
    }

    @PutMapping("/addresses/{addressId}")
    public ResponseEntity<AddressDto> updateAddress(@PathVariable Long addressId,
                                                    @Valid @RequestBody AddressDto dto) {
        return ResponseEntity.ok(customerService.updateAddress(addressId, dto));
    }

    @DeleteMapping("/addresses/{addressId}")
    public ResponseEntity<?> deleteAddress(@PathVariable Long addressId) {
        customerService.deleteAddress(addressId);
        return ResponseEntity.ok("Address deleted successfully");
    }

    // ========== ADMIN MANAGEMENT APIs ==========

    @GetMapping("/admin/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<UserProfileDto>> getAllCustomers(Pageable pageable) {
        return ResponseEntity.ok(customerService.getAllCustomers(pageable));
    }

    @PutMapping("/admin/{userId}/block")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> blockCustomer(@PathVariable Long userId) {
        customerService.blockCustomer(userId);
        return ResponseEntity.ok("Customer blocked successfully");
    }

    @PutMapping("/admin/{userId}/unblock")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> unblockCustomer(@PathVariable Long userId) {
        customerService.unblockCustomer(userId);
        return ResponseEntity.ok("Customer unblocked successfully");
    }
}