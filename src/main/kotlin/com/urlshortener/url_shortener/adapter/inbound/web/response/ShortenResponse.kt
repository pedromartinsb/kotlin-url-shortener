package com.urlshortener.url_shortener.adapter.inbound.web.response

data class ShortenResponse(
    val slug: String,
    val originalUrl: String,
    val shortUrl: String
)
