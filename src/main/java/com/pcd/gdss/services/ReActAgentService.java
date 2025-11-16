package com.GDSS.react_agent.service;

import com.GDSS.react_agent.model.*;

import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReActAgentService {

    

    private Map<String, List<String>> conversationHistory = new HashMap<>(); // Session-based chat history

    public DecisionResponse processDecision(String sessionId, List<DeciderRanking> rankings) {
        // Basic conflict detection
        ConflictResult conflictResult = detectConflict(rankings);

        // Step 2: Reason about conflicts using LLM
        String reasoningPrompt = buildReasoningPrompt(rankings, conflictResult);
        String reasoning = callLLM(reasoningPrompt);

        // Basic conflict resolution
        Alternative finalAlternative = resolveConflict(rankings, conflictResult);
        if (conflictResult.isHasConflict()) {
            reasoning += "\nConflicts resolved: Selected " + finalAlternative.getName() + " as a compromise.";
        } else {
            reasoning += "\nNo conflicts detected: Selected " + finalAlternative.getName();
        }

        // Step 4: Generate initial explanation
        String explanationPrompt = buildExplanationPrompt(finalAlternative, reasoning);
        String explanation = callLLM(explanationPrompt);

        // Store initial conversation
        conversationHistory.putIfAbsent(sessionId, new ArrayList<>());
        conversationHistory.get(sessionId).add("System: " + explanation);

        return new DecisionResponse(finalAlternative, explanation);
    }

    public ChatResponse handleUserQuery(String sessionId, String userQuery) {
        // Step 5: Handle user follow-up questions
        String context = String.join("\n", conversationHistory.getOrDefault(sessionId, new ArrayList<>()));
        String discussionPrompt = buildDiscussionPrompt(context, userQuery);
        String response = callLLM(discussionPrompt);

        // Update conversation history
        conversationHistory.get(sessionId).add("User: " + userQuery);
        conversationHistory.get(sessionId).add("System: " + response);

        return new ChatResponse(response);
    }

    private ConflictResult detectConflict(List<DeciderRanking> rankings) {
        ConflictResult result = new ConflictResult();
        if (rankings.size() < 2) {
            result.setHasConflict(false);
            result.setDetails("Only one decider, no conflict possible.");
            return result;
        }

        // Get top alternative for each decider
        List<Alternative> topAlternatives = rankings.stream()
                .map(r -> r.getRankedAlternatives().stream()
                        .max((a1, a2) -> Double.compare(a1.getScore(), a2.getScore()))
                        .orElse(new Alternative()))
                .collect(Collectors.toList());

        // Check if top alternatives differ or scores vary significantly (threshold: 0.2)
        double maxScoreDiff = topAlternatives.stream()
                .mapToDouble(Alternative::getScore)
                .max().orElse(0.0) - topAlternatives.stream()
                .mapToDouble(Alternative::getScore)
                .min().orElse(0.0);
        boolean differentTops = topAlternatives.stream()
                .map(Alternative::getName)
                .distinct()
                .count() > 1;

        result.setHasConflict(differentTops || maxScoreDiff > 0.2);
        result.setDetails("Conflict detected: " + (differentTops ? "Different top preferences" : "Score difference > 0.2"));
        result.setTopAlternative(topAlternatives.get(0)); // Set the first top alternative
        return result;
    }

    private Alternative resolveConflict(List<DeciderRanking> rankings, ConflictResult conflictResult) {
        // Calculate average score for each alternative across all deciders
        Map<String, Double> averageScores = new HashMap<>();
        for (DeciderRanking ranking : rankings) {
            for (Alternative alt : ranking.getRankedAlternatives()) {
                averageScores.merge(alt.getName(), alt.getScore(), (a, b) -> (a + b) / 2);
            }
        }

        // Find the alternative with the highest average score
        return averageScores.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(entry -> new Alternative(entry.getKey(), entry.getValue()))
                .orElse(new Alternative("B", 0.0)); // Fallback to "B" if empty
    }

    private String buildReasoningPrompt(List<DeciderRanking> rankings, ConflictResult conflictResult) {
        String rankingText = rankings.stream()
                .map(r -> "Decider " + r.getDeciderId() + ": " + r.getRankedAlternatives().stream()
                        .map(Alternative::getName)
                        .collect(Collectors.joining(" > ")))
                .collect(Collectors.joining("\n"));
        return "You are a decision support agent. Given the rankings:\n" +
               rankingText + "\n" +
               "Conflict detection result: " + conflictResult.getDetails() + "\n" +
               "Explain if there is a conflict and why in simple terms.";
    }

    private String buildExplanationPrompt(Alternative finalAlternative, String reasoning) {
        return "You are a decision support agent. Given the final selected alternative: " +
               finalAlternative.getName() + "\n" +
               "And the reasoning: " + reasoning + "\n" +
               "Provide a clear, human-readable explanation of why this alternative was chosen.";
    }

    private String buildDiscussionPrompt(String context, String userQuery) {
        return "You are a decision support agent. The conversation history is:\n" +
               context + "\n" +
               "User asks: " + userQuery + "\n" +
               "Respond in a clear, human-readable way, explaining the decision process as needed.";
    }

    private String callLLM(String prompt) {
        // Mock LLM response for testing (replace with real API call if you have a key)
        return "Mock LLM response: Based on the prompt '" + prompt + "', the decision is reasonable.";
    }
}

// Temporary class for resolution request (your colleague may adjust this)
class ResolutionRequest {
    private List<DeciderRanking> rankings;
    private ConflictResult conflictResult;

    public ResolutionRequest(List<DeciderRanking> rankings, ConflictResult conflictResult) {
        this.rankings = rankings;
        this.conflictResult = conflictResult;
    }

    public List<DeciderRanking> getRankings() {
        return rankings;
    }

    public void setRankings(List<DeciderRanking> rankings) {
        this.rankings = rankings;
    }

    public ConflictResult getConflictResult() {
        return conflictResult;
    }

    public void setConflictResult(ConflictResult conflictResult) {
        this.conflictResult = conflictResult;
    }
}