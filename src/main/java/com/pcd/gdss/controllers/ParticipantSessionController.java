package com.pcd.gdss.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pcd.gdss.models.ParticipantSession;
import com.pcd.gdss.services.ParticipantSessionService;

@RestController
@RequestMapping("api/auth/participant-decisions")

public class ParticipantSessionController {
        @Autowired
    private ParticipantSessionService participantService;

    // Submit a participant's full decision (AHP + evaluations)
    @PostMapping("/{sessionId}/{userId}/submit")
    public ResponseEntity<String> submit(
            @PathVariable String sessionId,
            @PathVariable String userId,
            @RequestBody ParticipantSession decision) {
        participantService.submit(sessionId, userId, decision.getLinguisticMatrix(),decision.getOptionEvaluations(),decision.getParicipantWeight(),decision.getConflictStrategy());
        return ResponseEntity.ok("Participant decision submitted.");
    }

    // View all decisions in a session
    @GetMapping("/{sessionId}/all")
    public ResponseEntity<List<ParticipantSession>> getAll(@PathVariable String sessionId) {
        return ResponseEntity.ok(participantService.getAllForSession(sessionId));
    }

    // View one participant's decision
    @GetMapping("/{sessionId}/{userId}")
    public ResponseEntity<ParticipantSession> getByUser(
            @PathVariable String sessionId,
            @PathVariable String userId) {
        return ResponseEntity.ok(participantService.getByUserAndSession(sessionId, userId));
    }

    
}
