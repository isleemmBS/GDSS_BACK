package com.pcd.gdss.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pcd.gdss.models.ParticipantSession;
import com.pcd.gdss.models.SessionDecision.CriterionData;
import com.pcd.gdss.repositories.ParticipantDecisionRepository;
import com.pcd.gdss.repositories.SessionRepository;
import com.pcd.gdss.services.FuzzyAHPService;

@RestController
@RequestMapping("/api/auth/ahp")
public class AHPController {

    @Autowired
    private FuzzyAHPService ahpService;

    @Autowired
    private ParticipantDecisionRepository participantRepo;

    @Autowired
    private SessionRepository sessionRepo;

    @PostMapping("/{sessionId}/{userId}/compute")
    public ParticipantSession computeWeights(@PathVariable String sessionId, @PathVariable String userId) {
        ParticipantSession pd = participantRepo.findBySessionIdAndUserId(sessionId, userId)
            .orElseThrow(() -> new RuntimeException("ParticipantSession not found"));

        List<String> criteriaNames = sessionRepo.findById(sessionId)
            .orElseThrow(() -> new RuntimeException("Session not found"))
            .getCriteriaNames();

        List<String> criteriaTypes = sessionRepo.findById(sessionId)
            .orElseThrow(() -> new RuntimeException("Session not found"))
            .getCriteriaTypes();
        

        List<CriterionData> weights = ahpService.computeWeights(criteriaNames, pd.getLinguisticMatrix(),criteriaTypes);
        pd.setCriteriaWeights(weights);

        return participantRepo.save(pd);
    }
}