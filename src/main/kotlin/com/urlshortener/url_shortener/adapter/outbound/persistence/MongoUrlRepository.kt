package com.urlshortener.url_shortener.adapter.outbound.persistence

import com.urlshortener.url_shortener.adapter.outbound.persistence.document.UrlDocument
import com.urlshortener.url_shortener.domain.model.ShortenedUrl
import com.urlshortener.url_shortener.domain.port.outbound.UrlRepository
import org.springframework.data.mongodb.core.MongoTemplate
import org.springframework.data.mongodb.core.query.Criteria
import org.springframework.data.mongodb.core.query.Query
import org.springframework.data.mongodb.core.query.Update
import org.springframework.stereotype.Component

@Component
class MongoUrlRepository(
    private val mongoTemplate: MongoTemplate
) : UrlRepository {

    override fun save(shortenedUrl: ShortenedUrl): ShortenedUrl {
        val document = shortenedUrl.toDocument()
        mongoTemplate.insert(document)
        return shortenedUrl
    }

    override fun findBySlug(slug: String): ShortenedUrl? {
        val query = Query(Criteria.where("_id").`is`(slug))
        return mongoTemplate.findOne(query, UrlDocument::class.java)?.toDomain()
    }

    override fun incrementClick(slug: String) {
        val query = Query(Criteria.where("_id").`is`(slug))
        val update = Update().inc("clickCount", 1)
        mongoTemplate.updateFirst(query, update, UrlDocument::class.java)
    }

    private fun ShortenedUrl.toDocument() = UrlDocument(
        slug = this.slug,
        originalUrl = this.originalUrl,
        clickCount = this.clickCount
    )

    private fun UrlDocument.toDomain() = ShortenedUrl(
        slug = this.slug,
        originalUrl = this.originalUrl,
        clickCount = this.clickCount
    )
}