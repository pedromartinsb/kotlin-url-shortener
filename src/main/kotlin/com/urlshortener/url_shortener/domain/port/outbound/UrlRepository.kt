package com.urlshortener.url_shortener.domain.port.outbound

import com.urlshortener.url_shortener.domain.model.ShortenedUrl

interface UrlRepository {
    fun save(shortenedUrl: ShortenedUrl): ShortenedUrl
    fun findBySlug(slug: String): ShortenedUrl?
    fun incrementClick(slug: String): Unit
}