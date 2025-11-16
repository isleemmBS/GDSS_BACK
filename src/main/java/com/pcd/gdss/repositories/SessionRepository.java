package com.pcd.gdss.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.pcd.gdss.models.SessionDecision;

import java.util.Optional;


@Repository
public interface SessionRepository extends MongoRepository<SessionDecision, String> {
    Optional<SessionDecision> findByNom(String nom);
}
