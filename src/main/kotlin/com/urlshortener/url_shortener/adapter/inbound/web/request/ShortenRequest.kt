package com.urlshortener.url_shortener.adapter.inbound.web.request

import jakarta.validation.constraints.NotBlank

data class ShortenRequest(
    @field:NotBlank(message = "URL must not be blank")
    val url: String
)
