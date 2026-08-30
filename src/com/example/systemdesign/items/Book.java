package com.example.systemdesign.items;

public class Book implements LibaryItem{
    private String title;
    private String uniqueId;
    private String author;
    private double value;

    public Book(String title, String uniqueId, String author, double value) {
        this.title = title;
        this.uniqueId = uniqueId;
        this.author = author;
        this.value = value;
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
        return days*10;
    }

    @Override
    public double getValue() {
        return this.value;
    }
}
