package com.blog.dto

import com.blog.model.BlogPost
import java.time.LocalDateTime

data class BlogPostDto(
    val id: Long,
    val title: String,
    val content: String,
    val summary: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val published: Boolean,
    val tags: Set<String>
)

data class CreateBlogPostRequest(
    val title: String,
    val content: String,
    val summary: String? = null,
    val published: Boolean = false,
    val tags: Set<String> = emptySet()
)

data class UpdateBlogPostRequest(
    val title: String? = null,
    val content: String? = null,
    val summary: String? = null,
    val published: Boolean? = null,
    val tags: Set<String>? = null
)

fun BlogPost.toDto() = BlogPostDto(
    id = id,
    title = title,
    content = content,
    summary = summary,
    createdAt = createdAt,
    updatedAt = updatedAt,
    published = published,
    tags = tags
)