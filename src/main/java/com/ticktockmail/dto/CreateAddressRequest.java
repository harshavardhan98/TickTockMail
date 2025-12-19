package com.ticktockmail.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateAddressRequest {

    @Pattern(regexp = "^[a-zA-Z0-9.-]+$", message = "Domain must contain only alphanumeric characters, dots, and hyphens")
    private String domain;

    @Min(value = 1, message = "Expiration time must be at least 1 minute")
    @Max(value = 1440, message = "Expiration time cannot exceed 1440 minutes (24 hours)")
    private Integer expiresInMinutes;
}
