package com.example.systemdesign.items;

public class DVD implements LibaryItem{

    private String title;
    public String uniqueId;
    private double value;
    private String artist;

    public DVD(String title, String uniqueId, double value, String artist) {
        this.title = title;
        this.uniqueId = uniqueId;
        this.value = value;
        this.artist = artist;
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public String getUniqueId() {
        return this.uniqueId;
    }

    @Override
    public double CalculateLateFee(int days) {
        return days*30;
    }

    @Override
    public double getValue() {
        return this.getValue();
    }
}
