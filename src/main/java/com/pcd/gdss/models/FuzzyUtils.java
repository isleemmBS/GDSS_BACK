package com.pcd.gdss.models;

import java.util.HashMap;
import java.util.Map;

public class FuzzyUtils {
        public static final Map<String, FuzzyTFN> scale = new HashMap<>();

    static {
        scale.put("Equal", new FuzzyTFN(1, 1, 1));
        scale.put("Low", new FuzzyTFN(1, 3, 5));
        scale.put("Medium", new FuzzyTFN(3, 5, 7));
        scale.put("High", new FuzzyTFN(5, 7, 9));
        scale.put("Very High", new FuzzyTFN(7, 9, 9));
    }

    public static FuzzyTFN get(String label) {
        return scale.getOrDefault(label, new FuzzyTFN(1, 1, 1));
    }
    
}
