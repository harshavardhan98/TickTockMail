package com.ticktockmail.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/domains")
@Tag(name = "Domain Management", description = "API for managing domains")
public class DomainController {

    @GetMapping
    @Operation(summary = "List available domains")
    public ResponseEntity<List<String>> getDomains() {
        // TODO: Implement in Phase 3
        return ResponseEntity.status(501).build();
    }
}

