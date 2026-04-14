package com.urlshortener.url_shortener.domain.error

sealed class DomainError(message: String) : Exception(message) {
    class UrlNotFound(slug: String) : DomainError("URL with slug '$slug' not found.")
    class InvalidUrl(url: String) : DomainError("The URL '$url' is not valid.")
    class SlugAlreadyExists(slug: String) : DomainError("The slug '$slug' already exists.")
}