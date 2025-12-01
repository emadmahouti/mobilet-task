package com.emad.core.presentation.model

data class ItemsContainer<T>(
    val results: List<T>,
    val pager: PagerEntity
)

data class PagerEntity (
    val page: Int,
    val limit: Int,
    val totalItems: Int,
    val totalPages: Int,
    val hasPrevPage: Boolean,
    val hasNextPage: Boolean,
)