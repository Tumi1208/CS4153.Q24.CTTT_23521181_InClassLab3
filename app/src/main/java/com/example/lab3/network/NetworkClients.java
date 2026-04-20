package com.example.lab3.network;

import com.example.lab3.ownapi.DummyJsonApiService;
import com.example.lab3.paging.GithubApiService;
import com.example.lab3.retrofit.MarsApiService;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public final class NetworkClients {
    private static final String MARS_BASE_URL = "https://android-kotlin-fun-mars-server.appspot.com/";
    private static final String DUMMY_JSON_BASE_URL = "https://dummyjson.com/";
    private static final String GITHUB_BASE_URL = "https://api.github.com/";

    private NetworkClients() {
    }

    public static MarsApiService createMarsApiService() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(MARS_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        return retrofit.create(MarsApiService.class);
    }

    public static DummyJsonApiService createDummyJsonApiService() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(DUMMY_JSON_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        return retrofit.create(DummyJsonApiService.class);
    }

    public static GithubApiService createGithubApiService() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(GITHUB_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        return retrofit.create(GithubApiService.class);
    }
}
