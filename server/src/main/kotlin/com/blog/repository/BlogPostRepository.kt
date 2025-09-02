package com.blog.repository

import com.blog.model.BlogPost
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface BlogPostRepository : JpaRepository<BlogPost, Long> {
    
    fun findByPublishedTrueOrderByCreatedAtDesc(): List<BlogPost>
    
    fun findByPublishedTrueAndTitleContainingIgnoreCaseOrderByCreatedAtDesc(title: String): List<BlogPost>
    
    @Query("SELECT p FROM BlogPost p WHERE p.published = true AND :tag MEMBER OF p.tags ORDER BY p.createdAt DESC")
    fun findByPublishedTrueAndTagsContaining(tag: String): List<BlogPost>
}