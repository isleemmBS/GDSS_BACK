package com.pcd.gdss.models;

import java.util.List;

public class TopsisInput {
    private List<String> alternatives;
    private List<String> criteria; // Add this field
    private double[][] matrix;
    private double[] weights;
    private List<String> criteriaTypes;

    public List<String> getAlternatives() {
        return alternatives;
    }

    public void setAlternatives(List<String> alternatives) {
        this.alternatives = alternatives;
    }

    public List<String> getCriteria() {
        return criteria;
    }

    public void setCriteria(List<String> criteria) {
        this.criteria = criteria;
    }

    public double[][] getMatrix() {
        return matrix;
    }

    public void setMatrix(double[][] matrix) {
        this.matrix = matrix;
    }

    public double[] getWeights() {
        return weights;
    }

    public void setWeights(double[] weights) {
        this.weights = weights;
    }

    public List<String> getCriteriaTypes() {
        return criteriaTypes;
    }

    public void setCriteriaTypes(List<String> criteriaTypes) {
        this.criteriaTypes = criteriaTypes;
    }
    
}
