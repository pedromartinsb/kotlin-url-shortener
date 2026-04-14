package com.urlshortener.url_shortener.application.service

import com.urlshortener.url_shortener.domain.error.DomainError
import com.urlshortener.url_shortener.domain.model.ShortenedUrl
import com.urlshortener.url_shortener.domain.port.inbound.UrlShortenerUseCase
import com.urlshortener.url_shortener.domain.port.outbound.SlugGenerator
import com.urlshortener.url_shortener.domain.port.outbound.UrlRepository
import org.springframework.stereotype.Service

@Service
class UrlShortenerService(
    private val urlRepository: UrlRepository,
    private val slugGenerator: SlugGenerator
) : UrlShortenerUseCase {

    override fun shorten(originalUrl: String): Result<ShortenedUrl> {
        if (!originalUrl.startsWith("http://") && !originalUrl.startsWith("https://")) {
            return Result.failure(DomainError.InvalidUrl(originalUrl))
        }

        val slug = slugGenerator.generate()
        val shortenedUrl = ShortenedUrl(slug, originalUrl)

        return Result.success(urlRepository.save(shortenedUrl))
    }

    override fun resolve(slug: String): Result<ShortenedUrl> {
        val url = urlRepository.findBySlug(slug)
            ?: return Result.failure(DomainError.UrlNotFound(slug))

        urlRepository.incrementClick(slug)
        return Result.success(url)
    }

    override fun getStats(slug: String): Result<ShortenedUrl> {
        val url = urlRepository.findBySlug(slug)
            ?: return Result.failure(DomainError.UrlNotFound(slug))

        return Result.success(url)
    }
}