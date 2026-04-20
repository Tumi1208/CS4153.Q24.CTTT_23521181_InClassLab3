package com.example.lab3.paging;

import com.google.gson.annotations.SerializedName;

public class GithubRepoOwner {
    @SerializedName("avatar_url")
    private String avatarUrl;

    public String getAvatarUrl() {
        return avatarUrl;
    }
}
