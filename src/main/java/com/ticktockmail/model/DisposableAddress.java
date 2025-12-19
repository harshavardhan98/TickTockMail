package com.ticktockmail.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Entity
@Table(name = "disposable_addresses", indexes = {
    @Index(name = "idx_email_address", columnList = "email_address"),
    @Index(name = "idx_expires_at", columnList = "expires_at"),
    @Index(name = "idx_domain", columnList = "domain")
})
@Getter
@Setter
@NoArgsConstructor
public class DisposableAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "email_address", unique = true, nullable = false)
    private String emailAddress;

    @Column(name = "domain", nullable = false)
    private String domain;

    @Column(name = "local_part", nullable = false)
    private String localPart;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "access_token", unique = true, nullable = false)
    private String accessToken;

    @Column(name = "email_count", nullable = false)
    private Integer emailCount = 0;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now(ZoneOffset.UTC);
    }

    public void incrementEmailCount() {
        this.emailCount++;
    }
}
