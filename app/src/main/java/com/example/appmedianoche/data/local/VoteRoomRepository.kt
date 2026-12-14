package com.example.appmedianoche.data.local

import com.example.appmedianoche.domain.model.Vote
import com.example.appmedianoche.domain.repository.IVoteRepository

class VoteRoomRepository(private val voteDao: VoteDao) : IVoteRepository {
    override suspend fun addVote(vote: Vote) = voteDao.insertVote(vote.toEntity())
}