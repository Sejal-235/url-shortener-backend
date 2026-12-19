package com.example.urlshortener.dto;

import java.time.LocalDateTime;

public record ShortUrlResponse(
    String originalUrl,
    String shortUrl,
    String shortCode,
    LocalDateTime createdAt,
    LocalDateTime expiresAt
) {}
