package com.pcd.gdss.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;

import com.pcd.gdss.models.ParticipantSession;
import com.pcd.gdss.models.SessionDecision;
import com.pcd.gdss.repositories.SessionRepository;
import com.pcd.gdss.services.SessionService;


@RestController
@RequestMapping("api/auth/sessions")
public class SessionController {

    @Autowired
    private SessionService sessionService;
    @Autowired
    private SessionRepository sessionRepository;

    @GetMapping
    public List<SessionDecision> GetAllSessions(){
        return sessionRepository.findAll();}
    
    @GetMapping("/{nom}")
    public Optional<SessionDecision> getMethodName(@PathVariable String nom) {
        return sessionRepository.findByNom(nom);
    }
    

    @PostMapping("/create")
public ResponseEntity<SessionDecision> createSession(@RequestBody SessionDecision sessionRequest) {
    SessionDecision session = sessionService.createSession(
        sessionRequest.getNom(),
        sessionRequest.getDescription(),
        sessionRequest.getParticipants(),
        sessionRequest.getOptions(),
        sessionRequest.getCriteria()
    );
    return ResponseEntity.status(201).body(session);
}


    @PostMapping("/{sessionId}/join/{userId}")
    public ResponseEntity<ParticipantSession> joinSession(
        @PathVariable String sessionId,
        @PathVariable String userId
    ) {
        ParticipantSession psession = sessionService.joinSession(sessionId, userId);
        return ResponseEntity.ok(psession);
    }
}