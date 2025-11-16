package com.pcd.gdss.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pcd.gdss.Adapter.TopsisInputBuilder;
import com.pcd.gdss.models.ParticipantSession;
import com.pcd.gdss.models.SessionDecision;
import com.pcd.gdss.models.TopsisInput;
import com.pcd.gdss.repositories.ParticipantDecisionRepository;
import com.pcd.gdss.repositories.SessionRepository;
import com.pcd.gdss.services.TopsisService;

@RestController
@RequestMapping("/api/auth/topsis")
public class TopsisController {

    @Autowired
    private TopsisService topsisService;
        @Autowired
    private ParticipantDecisionRepository participantRepo;
        @Autowired
    private SessionRepository sessionRepo;
    


    @PostMapping("/{sessionId}/{userId}/compute")
    public ResponseEntity<?> calculateTopsis(@PathVariable String sessionId, @PathVariable String userId) {
         ParticipantSession pd = participantRepo.findBySessionIdAndUserId(sessionId, userId)
            .orElseThrow(() -> new RuntimeException("ParticipantSession not found"));
         SessionDecision session = sessionRepo.findById(sessionId).orElseThrow();

         TopsisInput input = TopsisInputBuilder.fromSingleParticipant(session, pd);
         Map<String, Double> result = topsisService.runTopsis(input);
         pd.setTopsisResult(result);
         participantRepo.save(pd);


        
        return ResponseEntity.ok(pd);
    }
}