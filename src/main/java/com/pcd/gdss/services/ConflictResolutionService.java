@Service
@RequiredArgsConstructor
public class ConflictResolutionService {

    private final ParticipantDecisionRepository participantDecisionRepository;
    private final ChebyshevService chebyshevService;
    private final SessionDecisionRepository sessionDecisionRepository;

    public void resolveMinorConflict(String sessionId) {
        List<ParticipantDecision> decisions = participantDecisionRepository.findBySessionId(sessionId);

        if (decisions.isEmpty()) return;

        // Get all alternatives
        Set<String> alternatives = decisions.get(0).getAlternativeScores().keySet();

        for (String alt : alternatives) {
            // Extract classification of this alternative for all participants
            Map<String, String> classifications = new HashMap<>();
            Map<String, Double> scores = new HashMap<>();
            Map<String, Double> weights = new HashMap<>();

            for (ParticipantDecision pd : decisions) {
                Double score = pd.getAlternativeScores().get(alt);
                if (score == null) continue;

                String classification = chebyshevService.classify(pd, score);
                classifications.put(pd.getParticipantId(), classification);
                scores.put(pd.getParticipantId(), score);
                weights.put(pd.getParticipantId(), pd.getWeight());
            }

            if (classifications.size() <= 1) continue; // no conflict with 1 person

            // Check if there's a minor conflict: all same group (low or high) but diff. classes
            if (isMinorConflict(classifications)) {
                // Resolve it

                double weightedSum = 0.0;
                double totalWeight = 0.0;
                for (Map.Entry<String, Double> entry : scores.entrySet()) {
                    String participantId = entry.getKey();
                    double score = entry.getValue();
                    double weight = weights.getOrDefault(participantId, 1.0);
                    weightedSum += score * weight;
                    totalWeight += weight;
                }

                double weightedMean = weightedSum / totalWeight;

                // Determine the highest weight expert involved
                String highestExpert = weights.entrySet().stream()
                        .filter(e -> classifications.containsKey(e.getKey()))
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse(null);

                if (highestExpert == null) continue;

                String newClass = chebyshevService.classify(participantDecisionRepository.findById(highestExpert).orElseThrow(), weightedMean);

                // Update all participants’ classifications for this alternative
                for (ParticipantDecision pd : decisions) {
                    if (pd.getAlternativeScores().containsKey(alt)) {
                        pd.getAlternativeClassifications().put(alt, newClass);
                        participantDecisionRepository.save(pd);
                    }
                }
            }
        }
    }

    private boolean isMinorConflict(Map<String, String> classifications) {
        Set<String> all = new HashSet<>(classifications.values());

        Set<String> lowGroup = Set.of("EL", "VL", "L", "M");
        Set<String> highGroup = Set.of("H", "VH", "EH");

        boolean allLow = all.stream().allMatch(lowGroup::contains);
        boolean allHigh = all.stream().allMatch(highGroup::contains);

        return all.size() > 1 && (allLow || allHigh);
    }
}