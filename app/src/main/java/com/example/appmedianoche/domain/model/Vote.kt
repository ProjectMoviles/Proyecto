package com.example.appmedianoche.domain.model

data class Vote(
    val id: Long = 0,
    val dishId: String,
    val score: Int,
    val recommends: Boolean
)
