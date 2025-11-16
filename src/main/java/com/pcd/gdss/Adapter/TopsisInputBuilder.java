package com.pcd.gdss.Adapter;

import java.util.List;
import java.util.Map;

import com.pcd.gdss.models.ParticipantSession;
import com.pcd.gdss.models.SessionDecision;
import com.pcd.gdss.models.TopsisInput;

public class TopsisInputBuilder {
    public static TopsisInput fromSingleParticipant(SessionDecision session, ParticipantSession participant) {
        List<String> options = session.getOptions(); // alternatives
        List<SessionDecision.CriterionData> sessionCriteria = session.getCriteria();

        int numOptions = options.size();
        int numCriteria = sessionCriteria.size();

        // 1. Alternatives and Criteria names/types
        List<String> criteriaNames = sessionCriteria.stream()
                .map(SessionDecision.CriterionData::getName)
                .toList();

        List<String> criteriaTypes = sessionCriteria.stream()
                .map(SessionDecision.CriterionData::getType)
                .toList();

        // 2. Weights: from AHP result of the participant
        double[] weights = participant.getCriteriaWeights().stream()
                .mapToDouble(SessionDecision.CriterionData::getWeight)
                .toArray();

        // 3. Matrix: options × criteria
        double[][] matrix = new double[numOptions][numCriteria];
        Map<String, List<Double>> evaluations = participant.getOptionEvaluations();

        for (int i = 0; i < numOptions; i++) {
            List<Double> scores = evaluations.get(options.get(i));
            for (int j = 0; j < numCriteria; j++) {
                matrix[i][j] = scores.get(j);
            }
        }

        // 4. Build TopsisInput
        TopsisInput input = new TopsisInput();
        input.setAlternatives(options);
        input.setCriteria(criteriaNames);
        input.setCriteriaTypes(criteriaTypes);
        input.setWeights(weights);
        input.setMatrix(matrix);

        return input;
    }
    
}
