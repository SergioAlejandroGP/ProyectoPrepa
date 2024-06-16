package com.example.gymapp.funciones;

import java.util.List;

public class Exercise {
    private String name;
    private int imageResId;
    private String description;
    private List<String> keywords;

    public Exercise(String name, int imageResId, String description, List<String> keywords) {
        this.name = name;
        this.imageResId = imageResId;
        this.description = description;
        this.keywords = keywords;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getKeywords() {
        return keywords;
    }
}
