package com.ticktockmail.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Entity
@Table(name = "emails", indexes = {
    @Index(name = "idx_disposable_address_id", columnList = "disposable_address_id"),
    @Index(name = "idx_received_at", columnList = "received_at"),
    @Index(name = "idx_expires_at", columnList = "expires_at"),
    @Index(name = "idx_message_id", columnList = "message_id")
})
@Getter
@Setter
@NoArgsConstructor
public class Email {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "disposable_address_id", nullable = false)
    private DisposableAddress disposableAddress;

    @Column(name = "message_id", unique = true, nullable = false)
    private String messageId;

    @Column(name = "from_address", nullable = false)
    private String fromAddress;

    @Column(name = "to_address", nullable = false)
    private String toAddress;

    @Column(name = "subject")
    private String subject;

    @Column(name = "body_text", columnDefinition = "TEXT")
    private String bodyText;

    @Column(name = "body_html", columnDefinition = "TEXT")
    private String bodyHtml;

    @Column(name = "received_at", nullable = false, updatable = false)
    private LocalDateTime receivedAt;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "attachments_count", nullable = false)
    private Integer attachmentsCount = 0;

    @Column(name = "size_bytes", nullable = false)
    private Long sizeBytes = 0L;

    @PrePersist
    protected void onCreate() {
        receivedAt = LocalDateTime.now(ZoneOffset.UTC);
    }
}
