package com.pcd.gdss.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pcd.gdss.models.ParticipantSession;
import com.pcd.gdss.models.SessionDecision;
import com.pcd.gdss.repositories.ParticipantDecisionRepository;
import com.pcd.gdss.repositories.SessionRepository;

//import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class SessionService {

    @Autowired
    private SessionRepository sessionRepository;
    @Autowired
    private ParticipantDecisionRepository ParticipantDecisionRepository;

    public SessionDecision createSession(String nom, String description, List<String> participants,List<String> options, List<SessionDecision.CriterionData> criteria) {
        SessionDecision session = new SessionDecision(nom, description, criteria);
        session.setParticipants(participants); 
        session.setOptions(options);
        return sessionRepository.save(session);
    }


   public ParticipantSession joinSession(String sessionId, String userId) {
    SessionDecision session = sessionRepository.findById(sessionId)
            .orElseThrow(() -> new RuntimeException("Session not found"));

    if (!session.getParticipants().contains(userId)) {
        throw new RuntimeException("Access denied: This user was not pre-approved to join the session.");
    }

    // If no ParticipantDecision yet, create one without input the input is managed in the participantSessionService
    Optional<ParticipantSession> existing = ParticipantDecisionRepository.findBySessionIdAndUserId(sessionId, userId);
    ParticipantSession pd;
    if (existing.isEmpty()) {
        pd = new ParticipantSession();
        pd.setUserId(userId);
        pd.setSessionId(sessionId);
        ParticipantDecisionRepository.save(pd);
    }else{pd=existing.get();}

    return pd;
}
}