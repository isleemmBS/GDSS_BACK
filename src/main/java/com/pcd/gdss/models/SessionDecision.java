package com.pcd.gdss.models;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Document(collection = "sessions")
public class SessionDecision {

    @Id
    private String id;
    private String nom;
    private String description;
    private List<String> participants = new ArrayList<>();
    private List<CriterionData> criteria = new ArrayList<>();
    private Map<String, ConflictResult> conflictReport = new HashMap<>();
    private List<String> options;

    public void setConflictReport(Map<String, ConflictResult> conflictReport) {
        this.conflictReport = conflictReport;
    }
    public Map<String,ConflictResult> getConflictReport(){
        return conflictReport;
    }

    public SessionDecision() {}

    public SessionDecision(String nom, String description, List<CriterionData> criteria) {
        this.nom = nom;
        this.description = description;
        this.criteria = criteria;
    }

    public static class CriterionData {
        private String name;
        private double weight;
        private String type;
        public CriterionData() {}

        public CriterionData(String name, double weight) {
            this.name = name;
            this.weight = weight;

        }
        public CriterionData(String name, double weight, String type) {
            this.name = name;
            this.weight = weight;
            this.type = type;

        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public double getWeight() { return weight; }
        public void setWeight(double weight) { this.weight = weight; }
        public String getType(){return type;}
        public void setType(String type){this.type=type;}
    }
    public List<String> getCriteriaNames() {
        return criteria.stream()
                       .map(CriterionData::getName)
                       .toList();
    }
    public List<String> getCriteriaTypes() {
        return criteria.stream()
                       .map(CriterionData::getType)
                       .toList();
    }
    
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getParticipants() { return participants; }
    public void setParticipants(List<String> participants) { this.participants = participants; }

    public List<CriterionData> getCriteria() { return criteria; }
    public void setCriteria(List<CriterionData> criteria) { this.criteria = criteria; }
    public List<String> getOptions(){return options;}
    public void setOptions(List<String> options ){
        this.options = options;
    }
}
