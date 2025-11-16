package com.pcd.gdss.services;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.pcd.gdss.models.TopsisInput;

@Service
public class TopsisService {

    public Map<String, Double> runTopsis(TopsisInput input) {
        // Validate input
        if (input == null) {
            throw new IllegalArgumentException("TopsisInput cannot be null");
        }
        if (input.getMatrix() == null || input.getMatrix().length == 0) {
            throw new IllegalArgumentException("Decision matrix cannot be empty");
        }
        if (input.getAlternatives() == null || input.getAlternatives().isEmpty()) {
            throw new IllegalArgumentException("Alternatives cannot be empty");
        }
        if (input.getWeights() == null || input.getWeights().length == 0) {
            throw new IllegalArgumentException("Weights cannot be empty");
        }
        if (input.getCriteriaTypes() == null || input.getCriteriaTypes().isEmpty()) {
            throw new IllegalArgumentException("Criteria types cannot be empty");
        }
        if (input.getMatrix().length != input.getAlternatives().size()) {
            throw new IllegalArgumentException("Matrix rows must match alternatives length");
        }
        if (input.getMatrix()[0].length != input.getWeights().length) {
            throw new IllegalArgumentException("Matrix columns must match weights length");
        }
        if (input.getCriteriaTypes().size() != input.getWeights().length) {
            throw new IllegalArgumentException("Criteria types length must match weights length");
        }

        double[][] normalized = normalizeMatrix(input.getMatrix());
        double[][] weighted = applyWeights(normalized, input.getWeights());

        double[] ideal = getIdealSolution(weighted, input.getCriteriaTypes());
        double[] antiIdeal = getAntiIdealSolution(weighted, input.getCriteriaTypes());

        double[] dPositive = calculateDistances(weighted, ideal);
        double[] dNegative = calculateDistances(weighted, antiIdeal);

        double[] closeness = calculateCloseness(dPositive, dNegative);

        Map<String, Double> result = new LinkedHashMap<>();
        for (int i = 0; i < closeness.length; i++) {
            result.put(input.getAlternatives().get(i), closeness[i]);
        }

        // Sort by descending closeness score
        return result.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    private double[][] normalizeMatrix(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] normalized = new double[rows][cols];
        double[] colSums = new double[cols];

        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                colSums[j] += Math.pow(matrix[i][j], 2);
            }
            colSums[j] = Math.sqrt(colSums[j]);
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                normalized[i][j] = colSums[j] == 0 ? 0 : matrix[i][j] / colSums[j]; // Fix divide-by-zero
            }
        }

        return normalized;
    }

    private double[][] applyWeights(double[][] matrix, double[] weights) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] weighted = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                weighted[i][j] = matrix[i][j] * weights[j];
            }
        }

        return weighted;
    }

    private double[] getIdealSolution(double[][] matrix, List<String> types) {
        int cols = matrix[0].length;
        double[] ideal = new double[cols];

        for (int j = 0; j < cols; j++) {
            final int col = j;
            if (types.get(j).equalsIgnoreCase("benefit")) {
                ideal[j] = Arrays.stream(matrix).mapToDouble(row -> row[col]).max().orElse(0.0);
            } else {
                ideal[j] = Arrays.stream(matrix).mapToDouble(row -> row[col]).min().orElse(0.0);
            }
        }

        return ideal;
    }

    private double[] getAntiIdealSolution(double[][] matrix, List<String> types) {
        int cols = matrix[0].length;
        double[] antiIdeal = new double[cols];

        for (int j = 0; j < cols; j++) {
            final int col = j;
            if (types.get(j).equalsIgnoreCase("benefit")) {
                antiIdeal[j] = Arrays.stream(matrix).mapToDouble(row -> row[col]).min().orElse(0.0);
            } else {
                antiIdeal[j] = Arrays.stream(matrix).mapToDouble(row -> row[col]).max().orElse(0.0);
            }
        }

        return antiIdeal;
    }

    private double[] calculateDistances(double[][] matrix, double[] target) {
        int rows = matrix.length;
        double[] distances = new double[rows];

        for (int i = 0; i < rows; i++) {
            double sum = 0.0;
            for (int j = 0; j < matrix[0].length; j++) {
                sum += Math.pow(matrix[i][j] - target[j], 2);
            }
            distances[i] = Math.sqrt(sum);
        }

        return distances;
    }

    private double[] calculateCloseness(double[] dPositive, double[] dNegative) {
        int n = dPositive.length;
        double[] closeness = new double[n];

        for (int i = 0; i < n; i++) {
            double denominator = dPositive[i] + dNegative[i];
            closeness[i] = denominator == 0 ? 0 : dNegative[i] / denominator; // Fix divide-by-zero
        }

        return closeness;
    }
}
