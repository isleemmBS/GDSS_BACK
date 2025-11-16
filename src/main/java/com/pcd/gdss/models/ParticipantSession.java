package com.pcd.gdss.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.pcd.gdss.models.SessionDecision.CriterionData;


@Document(collection = "participant_decisions")

public class ParticipantSession  {
    @Id
    private String id;
    private String sessionId;
    private String userId;
    private List<List<String>> linguisticMatrix = new ArrayList<>();
    private Map<String, List<Double>> optionEvaluations = new HashMap<>();
    private String conflictStrategy;
    private long participantWeight;
    //output du AHP
    private List<CriterionData> criteriaWeights = new ArrayList<>();
    private Map<String, Double> topsisResult = new HashMap<>();
    public String getConflictStrategy() {
        return conflictStrategy;
    }
    public long getParicipantWeight(){
        return participantWeight;
    }
    public void setConflictStrategy( String conflictStrategy){
        this.conflictStrategy=conflictStrategy;
    }
    public void setParticipantWeight(long participantWeight){
        this.participantWeight = participantWeight; 
    }

    public Map<String, Double> getTopsisResult() {
        return topsisResult;
    }

    public void setTopsisResult(Map<String, Double> topsisResult) {
        this.topsisResult = topsisResult;
    }

    public Map<String, List<Double>> getOptionEvaluations(){
        return optionEvaluations;

    }
    public void setOptionEvaluation(Map<String, List<Double>> optionEvalution){
        this.optionEvaluations = optionEvalution;
    }
    public ParticipantSession(List<List<String>> LinguisticMatrix) {
        this.linguisticMatrix = LinguisticMatrix;

    }
    public ParticipantSession(){}


    public String getId() {
        return id;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<List<String>> getLinguisticMatrix() {
        return linguisticMatrix;
    }

    public void setLinguisticMatrix(List<List<String>> linguisticMatrix) {
        this.linguisticMatrix = linguisticMatrix;
    }

    public List<CriterionData> getCriteriaWeights() {
        return criteriaWeights;
    }

    public void setCriteriaWeights(List<CriterionData> criteriaWeights) {
        this.criteriaWeights = criteriaWeights;
    }

    
}
