package com.pcd.gdss.models;

public class FuzzyTFN {
    public double l, m, u;

    public FuzzyTFN(double l, double m, double u) {
        this.l = l;
        this.m = m;
        this.u = u;
    }

    public double defuzzify() {
        return (l + m + u) / 3.0;
    }
    
}
