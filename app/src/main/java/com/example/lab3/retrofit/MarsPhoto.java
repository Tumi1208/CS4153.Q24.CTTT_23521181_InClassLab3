package com.example.lab3.retrofit;

import com.google.gson.annotations.SerializedName;

public class MarsPhoto {
    private String id;

    @SerializedName("img_src")
    private String imageUrl;

    public String getId() {
        return id;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
