package com.urlshortener.url_shortener.adapter.outbound.generator

import com.urlshortener.url_shortener.domain.port.outbound.SlugGenerator
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class NanoIdSlugGenerator: SlugGenerator {
    override fun generate(): String {
        return UUID.randomUUID().toString().replace("-", "").take(8)
    }
}