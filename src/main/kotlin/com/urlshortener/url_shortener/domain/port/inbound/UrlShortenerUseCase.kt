package com.urlshortener.url_shortener.domain.port.inbound

import com.urlshortener.url_shortener.domain.model.ShortenedUrl

interface UrlShortenerUseCase {
    fun shorten(originalUrl: String): Result<ShortenedUrl>
    fun resolve(slug: String): Result<ShortenedUrl>
    fun getStats(slug: String): Result<ShortenedUrl>
}