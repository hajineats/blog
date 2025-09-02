package com.blog.service

import com.blog.dto.BlogPostDto
import com.blog.dto.CreateBlogPostRequest
import com.blog.dto.UpdateBlogPostRequest
import com.blog.dto.toDto
import com.blog.model.BlogPost
import com.blog.repository.BlogPostRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class BlogPostService(private val blogPostRepository: BlogPostRepository) {

    fun getAllPublishedPosts(): List<BlogPostDto> {
        return blogPostRepository.findByPublishedTrueOrderByCreatedAtDesc()
            .map { it.toDto() }
    }

    fun getPostById(id: Long): BlogPostDto? {
        return blogPostRepository.findByIdOrNull(id)?.toDto()
    }

    fun getPublishedPostById(id: Long): BlogPostDto? {
        return blogPostRepository.findByIdOrNull(id)
            ?.takeIf { it.published }
            ?.toDto()
    }

    fun searchPosts(query: String): List<BlogPostDto> {
        return blogPostRepository.findByPublishedTrueAndTitleContainingIgnoreCaseOrderByCreatedAtDesc(query)
            .map { it.toDto() }
    }

    fun getPostsByTag(tag: String): List<BlogPostDto> {
        return blogPostRepository.findByPublishedTrueAndTagsContaining(tag)
            .map { it.toDto() }
    }

    fun createPost(request: CreateBlogPostRequest): BlogPostDto {
        val post = BlogPost(
            title = request.title,
            content = request.content,
            summary = request.summary,
            published = request.published,
            tags = request.tags
        )
        return blogPostRepository.save(post).toDto()
    }

    fun updatePost(id: Long, request: UpdateBlogPostRequest): BlogPostDto? {
        val existingPost = blogPostRepository.findByIdOrNull(id) ?: return null
        
        val updatedPost = existingPost.copy(
            title = request.title ?: existingPost.title,
            content = request.content ?: existingPost.content,
            summary = request.summary ?: existingPost.summary,
            published = request.published ?: existingPost.published,
            tags = request.tags ?: existingPost.tags,
            updatedAt = LocalDateTime.now()
        )
        
        return blogPostRepository.save(updatedPost).toDto()
    }

    fun deletePost(id: Long): Boolean {
        return if (blogPostRepository.existsById(id)) {
            blogPostRepository.deleteById(id)
            true
        } else {
            false
        }
    }

    fun getAllTags(): Set<String> {
        return blogPostRepository.findAll()
            .flatMap { it.tags }
            .toSet()
    }
}