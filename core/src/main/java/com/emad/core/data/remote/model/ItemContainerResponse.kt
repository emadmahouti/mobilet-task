package com.emad.core.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItemContainerResponse<T>(
    @SerialName("orders")
    val results: List<T>,

    @SerialName("pager")
    val pager: PagerResponse
)

@Serializable
data class PagerResponse (
    @SerialName("page")
    val page: Int,

    @SerialName("limit")
    val limit: Int,

    @SerialName("totalItems")
    val totalItems: Int,

    @SerialName("totalPages")
    val totalPages: Int,

    @SerialName("hasPrevPage")
    val hasPrevPage: Boolean,

    @SerialName("hasNextPage")
    val hasNextPage: Boolean,
)