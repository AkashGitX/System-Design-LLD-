package com.example.systemdesign;

public class LateFeeCalculator {
    public double CalculateTotalLateFee(LateFeeCalculatable[] items, int days){ //--> Dependency inversion where it takes interface instead of concat class--> coding for abstruction
        double totalLateFee=0;
        for (LateFeeCalculatable item : items) {
            totalLateFee += item.CalculateLateFee(days);
        }
        return totalLateFee;
    }
}
