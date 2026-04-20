package com.example.lab3.paging;

import com.google.gson.annotations.SerializedName;

import java.util.Collections;
import java.util.List;

public class GithubRepoSearchResponse {
    @SerializedName("total_count")
    private int totalCount;

    private List<GithubRepo> items;

    public int getTotalCount() {
        return totalCount;
    }

    public List<GithubRepo> getItems() {
        return items == null ? Collections.emptyList() : items;
    }
}
