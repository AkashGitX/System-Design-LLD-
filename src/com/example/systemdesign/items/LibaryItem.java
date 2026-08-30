package com.example.systemdesign.items;

import com.example.systemdesign.LateFeeCalculatable;

public interface LibaryItem extends
        LateFeeCalculatable { //--> Interface Segregation
    //Singleton & also Open and closed Principle
    String getTitle();
    String getUniqueId();
   // int CalculateLateFee(int days); -->Interface segregation
    double getValue();
}
