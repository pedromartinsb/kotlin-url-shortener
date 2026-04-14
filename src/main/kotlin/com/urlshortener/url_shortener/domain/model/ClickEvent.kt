package com.urlshortener.url_shortener.domain.model

import java.time.Instant

data class ClickEvent(
    val slug: String,
    val clickedAt: Instant = Instant.now()
)
