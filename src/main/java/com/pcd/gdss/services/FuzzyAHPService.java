package com.pcd.gdss.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pcd.gdss.models.FuzzyTFN;
import com.pcd.gdss.models.FuzzyUtils;
import com.pcd.gdss.models.SessionDecision.CriterionData;

@Service
public class FuzzyAHPService {
    
     public List<CriterionData> computeWeights(List<String> criteriaNames, List<List<String>> linguisticMatrix,List<String> criteriaTypes) {
        int n = linguisticMatrix.size();
        List<List<FuzzyTFN>> fuzzyMatrix = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            List<FuzzyTFN> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add(FuzzyUtils.get(linguisticMatrix.get(i).get(j)));
            }
            fuzzyMatrix.add(row);
        }

        // Column Sums
        List<FuzzyTFN> colSums = new ArrayList<>();
        for (int j = 0; j < n; j++) {
            double l = 0, m = 0, u = 0;
            for (int i = 0; i < n; i++) {
                FuzzyTFN f = fuzzyMatrix.get(i).get(j);
                l += f.l; m += f.m; u += f.u;
            }
            colSums.add(new FuzzyTFN(l, m, u));
        }

        // Normalize and average each row
        List<Double> weights = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            double l = 0, m = 0, u = 0;
            for (int j = 0; j < n; j++) {
                FuzzyTFN val = fuzzyMatrix.get(i).get(j);
                FuzzyTFN col = colSums.get(j);
                l += val.l / col.u;
                m += val.m / col.m;
                u += val.u / col.l;
            }
            weights.add((l + m + u) / (3 * n));
        }

        // Normalize
        double total = weights.stream().mapToDouble(Double::doubleValue).sum();
        for (int i = 0; i < weights.size(); i++) {
            weights.set(i, weights.get(i) / total);
        }

        List<CriterionData> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            result.add(new CriterionData(criteriaNames.get(i), weights.get(i), criteriaTypes.get(i)));
        }

        return result;
    }
    
}
