package com.urlshortener.url_shortener.adapter.outbound.persistence.document

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.Instant

@Document(collection = "urls")
data class UrlDocument(
    @Id val slug: String,
    val originalUrl: String,
    val createdAt: Instant = Instant.now(),
    val clickCount: Long = 0
)
