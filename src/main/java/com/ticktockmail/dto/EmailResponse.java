package com.ticktockmail.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class EmailResponse {

    private Long id;
    private String messageId;
    private String fromAddress;
    private String toAddress;
    private String subject;
    private String bodyText;
    private String bodyHtml;
    private LocalDateTime receivedAt;
    private LocalDateTime expiresAt;
    private Integer attachmentsCount;
    private Long sizeBytes;
    private List<AttachmentResponse> attachments;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AttachmentResponse {
        private Long id;
        private String filename;
        private String contentType;
        private Long sizeBytes;
    }
}
