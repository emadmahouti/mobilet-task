package com.emad.core.data.remote.mapper

import com.emad.core.data.remote.model.ItemContainerResponse
import com.emad.core.presentation.model.ItemsContainer
import com.emad.core.presentation.model.PagerEntity

fun<T, R> ItemContainerResponse<T>.map(block: (T) -> R): ItemsContainer<R> {
    return ItemsContainer(
        results = this.results.map { block(it) },
        pager = PagerEntity(
            page = this.pager.page,
            limit = this.pager.limit,
            totalItems = this.pager.totalItems,
            totalPages = this.pager.totalPages,
            hasPrevPage = this.pager.hasPrevPage,
            hasNextPage = this.pager.hasNextPage,
        )
    )
}