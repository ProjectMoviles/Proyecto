package com.example.appmedianoche.domain.repository

import com.example.appmedianoche.domain.model.Vote

interface IVoteRepository {
    suspend fun addVote(vote: Vote)
}