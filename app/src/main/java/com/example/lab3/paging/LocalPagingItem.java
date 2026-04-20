package com.example.lab3.paging;

public class LocalPagingItem {
    private final int id;
    private final String title;
    private final String subtitle;

    public LocalPagingItem(int id, String title, String subtitle) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }
}
