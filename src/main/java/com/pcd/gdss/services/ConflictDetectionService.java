package com.pcd.gdss.services;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.pcd.gdss.models.ConflictResult;
import com.pcd.gdss.models.ParticipantSession;

public class ConflictDetectionService {
    private static final Set<String> HIGH_CLASSES = Set.of("H", "VH", "EH");
    private static final Set<String> LOW_CLASSES = Set.of("L", "VL", "EL");

    public Map<String, ConflictResult> detectConflictsPerExpert(List<ParticipantSession> participants, List<String> alternatives) {
        // Map: alternative → list of class labels from each expert
        Map<String, List<String>> altClasses = new HashMap<>();
        for (String alt : alternatives) {
            altClasses.put(alt, new ArrayList<>());
        }

        for (ParticipantSession ps : participants) {
            Map<String, Double> topsisScores = ps.getTopsisResult();
            if (topsisScores == null || topsisScores.isEmpty()) continue;

            // Calculate mean and std deviation for this expert
            Collection<Double> values = topsisScores.values();
            double mean = values.stream().mapToDouble(Double::doubleValue).average().orElse(0);
            double std = Math.sqrt(values.stream().mapToDouble(v -> Math.pow(v - mean, 2)).sum() / values.size());

            for (Map.Entry<String, Double> entry : topsisScores.entrySet()) {
                String alt = entry.getKey();
                double score = entry.getValue();
                String classification = classify(score, mean, std);
                altClasses.get(alt).add(classification);
            }
        }

        // Now detect conflicts
        Map<String, ConflictResult> result = new HashMap<>();

        for (Map.Entry<String, List<String>> entry : altClasses.entrySet()) {
            String alt = entry.getKey();
            List<String> classLabels = entry.getValue();
            boolean hasHigh = classLabels.stream().anyMatch(HIGH_CLASSES::contains);
            boolean hasLow = classLabels.stream().anyMatch(LOW_CLASSES::contains);

            String explanation = String.format("Classes from experts: %s", classLabels);

            if (hasHigh && hasLow) {
                result.put(alt, new ConflictResult("Major Conflict", explanation));
            } else if (classLabels.stream().distinct().count() > 1) {
                result.put(alt, new ConflictResult("Minor Conflict", explanation));
            } else {
                result.put(alt, new ConflictResult("No Conflict", explanation));
            }
        }

        return result;
    }

    private String classify(double score, double mean, double std) {
        if (score <= mean - 3 * std) return "EL";
        if (score <= mean - 2 * std) return "VL";
        if (score <= mean - 1 * std) return "L";
        if (score <= mean + 1 * std) return "M";
        if (score <= mean + 2 * std) return "H";
        if (score <= mean + 3 * std) return "VH";
        return "EH";
    }
    
}
