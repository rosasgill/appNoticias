package com.leonardo.noticias.serializers
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class TopStorySerializer (
    val section: String,
    val subsection: String,
    val title: String,
    val abstract: String,
    @SerialName("published_date") val publishedDate: String

)