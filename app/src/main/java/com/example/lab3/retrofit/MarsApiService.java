package com.example.lab3.retrofit;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface MarsApiService {
    @GET("photos")
    Call<List<MarsPhoto>> getPhotos();
}
