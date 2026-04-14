package com.urlshortener.url_shortener.domain.model

import java.time.Instant

data class ShortenedUrl(
    val slug: String,
    val originalUrl: String,
    val createdAt: Instant = Instant.now(),
    val clickCount: Long = 0
)
