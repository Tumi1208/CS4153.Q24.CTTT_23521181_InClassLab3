package com.example.lab3.ownapi;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface DummyJsonApiService {
    @GET("products")
    Call<DummyProductResponse> getProducts(
            @Query("limit") int limit,
            @Query("skip") int skip
    );
}
