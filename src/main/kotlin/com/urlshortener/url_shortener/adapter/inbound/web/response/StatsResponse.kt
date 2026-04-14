package com.urlshortener.url_shortener.adapter.inbound.web.response

import java.time.Instant

data class StatsResponse(
    val slug: String,
    val originalUrl: String,
    val clickCount: Long,
    val createdAt: Instant
)
