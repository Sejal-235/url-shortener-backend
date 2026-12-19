package com.example.urlshortener.dto;

import java.time.LocalDateTime;

public record UrlStatsResponse(
    String originalUrl,
    String shortCode,
    Long clickCount,
    LocalDateTime createdAt,
    LocalDateTime expiresAt
) {}
