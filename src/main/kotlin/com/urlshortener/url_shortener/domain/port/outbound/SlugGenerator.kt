package com.urlshortener.url_shortener.domain.port.outbound

interface SlugGenerator {
    fun generate(): String
}