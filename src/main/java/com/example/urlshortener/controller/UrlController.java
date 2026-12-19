
package com.example.urlshortener.controller;

import com.example.urlshortener.entity.ShortUrl;
import com.example.urlshortener.service.ShortUrlService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

@RestController
public class UrlController {

    private final ShortUrlService service;

    public UrlController(ShortUrlService service) {
        this.service = service;
    }

    @PostMapping("/api/shorten")
    public Map<String, String> shortenUrl(
            @RequestBody Map<String, String> request) {

    	String originalUrl = request.get("originalUrl");
    	String customCode = request.get("customCode");
    	ShortUrl savedUrl = service.createShortUrl(originalUrl, customCode);
        String shortUrl = "http://localhost:8081/"
                + savedUrl.getShortCode();

        return Map.of(
                "originalUrl", savedUrl.getOriginalUrl(),
                "shortUrl", shortUrl,
                "shortCode", savedUrl.getShortCode()
        );
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectUrl(
            @PathVariable String shortCode) {

        String originalUrl = service.getOriginalUrl(shortCode);

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(java.net.URI.create(originalUrl))
                .build();
    }
    @GetMapping("/api/urls/{shortCode}")
    public Map<String, Object> getUrlDetails(
            @PathVariable String shortCode) {

        ShortUrl url = service.getUrlDetails(shortCode);

        return Map.of(
                "shortCode", url.getShortCode(),
                "originalUrl", url.getOriginalUrl(),
                "shortUrl", "http://localhost:8081/" + url.getShortCode(),
                "clickCount", url.getClickCount(),
                "createdAt", url.getCreatedAt(),
                "expiresAt", url.getExpiresAt()
        );
    }
    @GetMapping("/api/urls")
    public java.util.List<ShortUrl> getAllUrls() {
        return service.getAllUrls();
    }
    @DeleteMapping("/api/urls/{shortCode}")
    public Map<String, String> deleteUrl(
            @PathVariable String shortCode) {

        service.deleteUrl(shortCode);

        return Map.of("message", "URL deleted successfully");
    }
    @GetMapping("/api/analytics")
    public Map<String, Object> getUrlAnalytics() {

        return service.getUrlAnalytics();
    }
}
