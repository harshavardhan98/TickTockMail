package com.ticktockmail.controller;

import com.ticktockmail.dto.AddressResponse;
import com.ticktockmail.dto.CreateAddressRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/addresses")
@Tag(name = "Address Management", description = "API for managing disposable email addresses")
public class AddressController {

    @PostMapping
    @Operation(summary = "Create a new disposable email address")
    public ResponseEntity<AddressResponse> createAddress(@Valid @RequestBody CreateAddressRequest request) {
        // TODO: Implement in Phase 2
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    @GetMapping("/{email}")
    @Operation(summary = "Get address details")
    public ResponseEntity<AddressResponse> getAddress(
            @PathVariable String email,
            @RequestHeader(value = "X-Access-Token", required = false) String accessToken) {
        // TODO: Implement in Phase 2
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "Delete an address")
    public ResponseEntity<Void> deleteAddress(
            @PathVariable String email,
            @RequestHeader(value = "X-Access-Token", required = false) String accessToken) {
        // TODO: Implement in Phase 2
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    @GetMapping("/{email}/emails")
    @Operation(summary = "List all emails for an address")
    public ResponseEntity<?> getEmails(
            @PathVariable String email,
            @RequestHeader(value = "X-Access-Token", required = false) String accessToken,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        // TODO: Implement in Phase 2
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}

