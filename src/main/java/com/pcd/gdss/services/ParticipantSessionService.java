package com.pcd.gdss.services;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pcd.gdss.models.ParticipantSession;
import com.pcd.gdss.repositories.ParticipantDecisionRepository;

@Service
public class ParticipantSessionService {
        @Autowired
    private ParticipantDecisionRepository participantRepo;

    public ParticipantSession submit(String sessionId, String userId, List<List<String>> linguisticMatrix,Map<String, List<Double>> optionEvaluations,long participantWeight , String conflictStrategy) {
        ParticipantSession pd = participantRepo.findBySessionIdAndUserId(sessionId, userId)
            .orElseThrow(() -> new RuntimeException("ParticipantDecision not initialized"));

        // Save inputs
        pd.setLinguisticMatrix(linguisticMatrix);
        pd.setOptionEvaluation(optionEvaluations);
        pd.setConflictStrategy(conflictStrategy);
        pd.setParticipantWeight(participantWeight);

        return participantRepo.save(pd);
    }

    public List<ParticipantSession> getAllForSession(String sessionId) {
        return participantRepo.findBySessionId(sessionId);
    }

    public ParticipantSession getByUserAndSession(String sessionId, String userId) {
        return participantRepo.findBySessionId(sessionId).stream()
                .filter(d -> d.getUserId().equals(userId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Decision not found"));
    }

    public void deleteBySession(String sessionId) {
        participantRepo.deleteAll(participantRepo.findBySessionId(sessionId));
    }













}


