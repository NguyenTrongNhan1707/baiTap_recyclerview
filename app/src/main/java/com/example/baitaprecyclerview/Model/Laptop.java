package com.example.baitaprecyclerview.Model;

public class Laptop {
    private String name;
    private int imageResourceId;

    public Laptop(String name, int imageResourceId) {
        this.name = name;
        this.imageResourceId = imageResourceId;
    }

    public String getName() {
        return name;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}
