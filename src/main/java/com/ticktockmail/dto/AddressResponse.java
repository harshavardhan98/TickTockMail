package com.ticktockmail.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddressResponse {
    private String email;
    private String accessToken;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private Integer emailCount;
    private Boolean isActive;
}
