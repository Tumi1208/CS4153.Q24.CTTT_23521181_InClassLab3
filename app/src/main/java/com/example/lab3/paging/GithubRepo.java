package com.example.lab3.paging;

import com.google.gson.annotations.SerializedName;

public class GithubRepo {
    private long id;

    @SerializedName("full_name")
    private String fullName;

    private String description;
    private String language;

    @SerializedName("stargazers_count")
    private int stars;

    @SerializedName("forks_count")
    private int forks;

    @SerializedName("html_url")
    private String htmlUrl;

    private GithubRepoOwner owner;

    public long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDescription() {
        return description;
    }

    public String getLanguage() {
        return language;
    }

    public int getStars() {
        return stars;
    }

    public int getForks() {
        return forks;
    }

    public String getHtmlUrl() {
        return htmlUrl;
    }

    public String getAvatarUrl() {
        return owner == null ? null : owner.getAvatarUrl();
    }
}
