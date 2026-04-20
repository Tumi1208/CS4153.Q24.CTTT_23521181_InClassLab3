package com.example.lab3.paging;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Query;

public interface GithubApiService {
    @Headers({
            "Accept: application/vnd.github+json",
            "User-Agent: lab3-android-app"
    })
    @GET("search/repositories")
    Call<GithubRepoSearchResponse> searchRepositories(
            @Query("q") String query,
            @Query("sort") String sort,
            @Query("page") int page,
            @Query("per_page") int perPage
    );
}
