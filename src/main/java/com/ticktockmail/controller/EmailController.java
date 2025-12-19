package com.ticktockmail.controller;

import com.ticktockmail.dto.EmailResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/emails")
@Tag(name = "Email Management", description = "API for retrieving emails")
public class EmailController {

    @GetMapping("/{emailId}")
    @Operation(summary = "Get email details by ID")
    public ResponseEntity<EmailResponse> getEmail(
            @PathVariable Long emailId,
            @RequestHeader(value = "X-Access-Token", required = false) String accessToken) {
        // TODO: Implement in Phase 2
        return ResponseEntity.status(501).build();
    }

    @GetMapping("/{emailId}/attachments/{attachmentId}")
    @Operation(summary = "Download attachment")
    public ResponseEntity<?> downloadAttachment(
            @PathVariable Long emailId,
            @PathVariable Long attachmentId,
            @RequestHeader(value = "X-Access-Token", required = false) String accessToken) {
        // TODO: Implement in Phase 3
        return ResponseEntity.status(501).build();
    }
}

