package com.blog.controller

import com.blog.dto.BlogPostDto
import com.blog.dto.CreateBlogPostRequest
import com.blog.dto.UpdateBlogPostRequest
import com.blog.service.BlogPostService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = ["http://localhost:3000"])
class BlogPostController(private val blogPostService: BlogPostService) {

    @GetMapping
    fun getAllPublishedPosts(): ResponseEntity<List<BlogPostDto>> {
        val posts = blogPostService.getAllPublishedPosts()
        return ResponseEntity.ok(posts)
    }

    @GetMapping("/{id}")
    fun getPostById(@PathVariable id: Long): ResponseEntity<BlogPostDto> {
        val post = blogPostService.getPublishedPostById(id)
        return if (post != null) {
            ResponseEntity.ok(post)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @GetMapping("/search")
    fun searchPosts(@RequestParam query: String): ResponseEntity<List<BlogPostDto>> {
        val posts = blogPostService.searchPosts(query)
        return ResponseEntity.ok(posts)
    }

    @GetMapping("/tags/{tag}")
    fun getPostsByTag(@PathVariable tag: String): ResponseEntity<List<BlogPostDto>> {
        val posts = blogPostService.getPostsByTag(tag)
        return ResponseEntity.ok(posts)
    }

    @GetMapping("/tags")
    fun getAllTags(): ResponseEntity<Set<String>> {
        val tags = blogPostService.getAllTags()
        return ResponseEntity.ok(tags)
    }

    @PostMapping
    fun createPost(@Valid @RequestBody request: CreateBlogPostRequest): ResponseEntity<BlogPostDto> {
        val post = blogPostService.createPost(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(post)
    }

    @PutMapping("/{id}")
    fun updatePost(
        @PathVariable id: Long,
        @Valid @RequestBody request: UpdateBlogPostRequest
    ): ResponseEntity<BlogPostDto> {
        val updatedPost = blogPostService.updatePost(id, request)
        return if (updatedPost != null) {
            ResponseEntity.ok(updatedPost)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun deletePost(@PathVariable id: Long): ResponseEntity<Void> {
        val deleted = blogPostService.deletePost(id)
        return if (deleted) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}