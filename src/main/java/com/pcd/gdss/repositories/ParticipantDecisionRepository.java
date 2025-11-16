package com.pcd.gdss.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.pcd.gdss.models.ParticipantSession;

@Repository
public interface ParticipantDecisionRepository extends MongoRepository<ParticipantSession, String> {
    Optional<ParticipantSession> findBySessionIdAndUserId(String sessionId, String userId);
    List<ParticipantSession> findBySessionId(String sessionId);
}
