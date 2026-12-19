
package com.example.urlshortener.service;

import com.example.urlshortener.entity.ShortUrl;
import com.example.urlshortener.repository.ShortUrlRepository;
import com.example.urlshortener.exception.ShortUrlNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.net.URI;
import java.net.URISyntaxException;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class ShortUrlService {

    private final ShortUrlRepository repository;

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final SecureRandom RANDOM = new SecureRandom();

    public ShortUrlService(ShortUrlRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ShortUrl createShortUrl(String originalUrl,String customCode) {
    	if (originalUrl == null || !isValidUrl(originalUrl)) {
            throw new IllegalArgumentException("Please enter a valid URL");
        }

    	String shortCode;

    	if (customCode != null && !customCode.isBlank()) {

    	    if (!customCode.matches("[a-zA-Z0-9]{3,20}")) {
    	        throw new IllegalArgumentException(
    	            "Custom code must contain 3 to 20 letters or numbers only"
    	        );
    	    }

    	    if (repository.existsByShortCode(customCode)) {
    	        throw new IllegalArgumentException("Custom short code already exists");
    	    }

    	    shortCode = customCode;

    	} else {

    	    do {
    	        shortCode = generateShortCode();
    	    } while (repository.existsByShortCode(shortCode));
    	}
        ShortUrl shortUrl = new ShortUrl();

        shortUrl.setOriginalUrl(originalUrl);
        shortUrl.setShortCode(shortCode);
        shortUrl.setClickCount(0L);
        shortUrl.setExpiresAt(LocalDateTime.now().plusDays(7));

        return repository.save(shortUrl);
    }

    @Transactional
   
    public String getOriginalUrl(String shortCode) {

        ShortUrl shortUrl = repository.findByShortCode(shortCode)
                .orElseThrow(() -> new ShortUrlNotFoundException("Short URL not found"));

        if (shortUrl.getExpiresAt() != null
                && shortUrl.getExpiresAt().isBefore(LocalDateTime.now())) {

            throw new ShortUrlNotFoundException("Short URL has expired");
        }

        repository.incrementClickCount(shortCode);

        return shortUrl.getOriginalUrl();
    }

    private String generateShortCode() {

        StringBuilder code = new StringBuilder();

        for (int i = 0; i < 7; i++) {
            int index = RANDOM.nextInt(CHARACTERS.length());
            code.append(CHARACTERS.charAt(index));
        }

        return code.toString();
    }

    public ShortUrl getUrlDetails(String shortCode) {

        return repository.findByShortCode(shortCode)
                .orElseThrow(() -> new ShortUrlNotFoundException("Short URL not found"));
    }
    private boolean isValidUrl(String url) {

        try {
            URI uri = new URI(url);

            return uri.getScheme() != null
                    && (uri.getScheme().equals("http")
                    || uri.getScheme().equals("https"))
                    && uri.getHost() != null;

        } catch (URISyntaxException e) {
            return false;
        }
    }
    public java.util.List<ShortUrl> getAllUrls() {
        return repository.findAll();
    }
    @Transactional
    public void deleteUrl(String shortCode) {

        ShortUrl shortUrl = repository.findByShortCode(shortCode)
                .orElseThrow(() -> new ShortUrlNotFoundException("Short URL not found"));

        repository.delete(shortUrl);
    }
    public Map<String, Object> getUrlAnalytics() {

        java.util.List<ShortUrl> urls = repository.findAll();

        long totalUrls = urls.size();

        long totalClicks = urls.stream()
                .mapToLong(url -> url.getClickCount())
                .sum();

        long activeUrls = urls.stream()
                .filter(url -> url.getExpiresAt() == null
                        || url.getExpiresAt().isAfter(LocalDateTime.now()))
                .count();

        long expiredUrls = totalUrls - activeUrls;

        return Map.of(
                "totalUrls", totalUrls,
                "totalClicks", totalClicks,
                "activeUrls", activeUrls,
                "expiredUrls", expiredUrls
        );
    }
}
