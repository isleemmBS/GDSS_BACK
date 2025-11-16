package com.pcd.gdss.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pcd.gdss.models.ConflictResult;
import com.pcd.gdss.models.ParticipantSession;
import com.pcd.gdss.models.SessionDecision;
import com.pcd.gdss.repositories.ParticipantDecisionRepository;
import com.pcd.gdss.repositories.SessionRepository;
import com.pcd.gdss.services.ConflictDetectionService;

@RestController
@RequestMapping("/api/auth/conflict")
public class ConflictController {
     @Autowired
    private SessionRepository sessionRepo;

    @Autowired
    private ParticipantDecisionRepository participantRepo;

    @Autowired
    private ConflictDetectionService conflictDetectionService;

    @GetMapping("/check/{sessionId}")
    public ResponseEntity<Map<String, ConflictResult>> detectConflict(@PathVariable String sessionId) {
        SessionDecision session = sessionRepo.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        List<ParticipantSession> participants = participantRepo.findBySessionId(sessionId);

        List<String> alternatives = session.getOptions();

        Map<String, ConflictResult> conflictReport = conflictDetectionService
                .detectConflictsPerExpert(participants, alternatives);

        session.setConflictReport(conflictReport);
        sessionRepo.save(session);

        return ResponseEntity.ok(conflictReport);
    }
    
}
