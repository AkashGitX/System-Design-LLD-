package com.example.systemdesign;

import com.example.systemdesign.items.LibaryItem;

public class Libary {
    private LibaryItem[] items;

    public Libary(LibaryItem[] items) {
        this.items = items;
    }
    public double calculateTotalValue(){
        double totalValue=0;
        for(LibaryItem item : items) { //Liskov Principle-> Where Parent replaced by any of it's child --> No risk
            totalValue += item.getValue();
        }
        return totalValue;
    }
}
