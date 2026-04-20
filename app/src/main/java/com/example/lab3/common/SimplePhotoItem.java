package com.example.lab3.common;

public class SimplePhotoItem {
    private final String title;
    private final String subtitle;
    private final String imageUrl;

    public SimplePhotoItem(String title, String subtitle, String imageUrl) {
        this.title = title;
        this.subtitle = subtitle;
        this.imageUrl = imageUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
