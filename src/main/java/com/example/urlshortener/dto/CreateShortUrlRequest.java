package com.example.urlshortener.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDateTime;

public record CreateShortUrlRequest(
    @NotBlank(message = "Original URL is required")
    @Pattern(regexp = "^https?://.+", message = "URL must start with http:// or https://")
    String originalUrl,
    LocalDateTime expiresAt
) {}
