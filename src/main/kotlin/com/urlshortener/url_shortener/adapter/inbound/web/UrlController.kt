package com.urlshortener.url_shortener.adapter.inbound.web

import com.urlshortener.url_shortener.adapter.inbound.web.request.ShortenRequest
import com.urlshortener.url_shortener.adapter.inbound.web.response.ShortenResponse
import com.urlshortener.url_shortener.adapter.inbound.web.response.StatsResponse
import com.urlshortener.url_shortener.domain.port.inbound.UrlShortenerUseCase
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class UrlController(
    private val useCase: UrlShortenerUseCase
) {

    @PostMapping("/shorten")
    fun shorten(@Valid @RequestBody request: ShortenRequest): ResponseEntity<Any> {
        return useCase.shorten(request.url)
            .fold(
                onSuccess = { url ->
                    ResponseEntity.ok(
                        ShortenResponse(
                            slug = url.slug,
                            originalUrl = url.originalUrl,
                            shortUrl = "http://localhost:8080/${url.slug}"
                        )
                    )
                },
                onFailure = { error ->
                    ResponseEntity.badRequest().body(mapOf("error" to error.message))
                }
            )
    }

    @GetMapping("/{slug}")
    fun resolve(@PathVariable slug: String): ResponseEntity<Any>{
        return useCase.resolve(slug)
            .fold(
                onSuccess = { url ->
                    ResponseEntity
                        .status(HttpStatus.FOUND)
                        .header("Location", url.originalUrl)
                        .build()
                },
                onFailure = { error ->
                    ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(mapOf("error" to error.message))
                }
            )
    }

    @GetMapping("/stats/{slug}")
    fun stats(@PathVariable slug: String): ResponseEntity<Any> {
        return useCase.getStats(slug)
            .fold(
                onSuccess = { url ->
                    ResponseEntity.ok(
                        StatsResponse(
                            slug = url.slug,
                            originalUrl = url.originalUrl,
                            clickCount = url.clickCount,
                            createdAt = url.createdAt
                        )
                    )
                },
                onFailure = { error ->
                    ResponseEntity.badRequest().body(mapOf("error" to error.message))
                }
            )
    }
}