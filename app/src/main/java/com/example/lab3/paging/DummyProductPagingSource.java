package com.example.lab3.paging;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.ListenableFuturePagingSource;
import androidx.paging.PagingState;

import com.example.lab3.network.NetworkClients;
import com.example.lab3.ownapi.DummyJsonApiService;
import com.example.lab3.ownapi.DummyProduct;
import com.example.lab3.ownapi.DummyProductResponse;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DummyProductPagingSource extends ListenableFuturePagingSource<Integer, DummyProduct> {
    private static final String TAG = "DummyProductPaging";
    private final DummyJsonApiService apiService = NetworkClients.createDummyJsonApiService();

    @NonNull
    @Override
    public ListenableFuture<LoadResult<Integer, DummyProduct>> loadFuture(@NonNull LoadParams<Integer> params) {
        int page = params.getKey() == null ? 0 : params.getKey();
        int loadSize = params.getLoadSize();
        int skip = page * loadSize;
        SettableFuture<LoadResult<Integer, DummyProduct>> future = SettableFuture.create();

        Call<DummyProductResponse> call = apiService.getProducts(loadSize, skip);
        call.enqueue(new Callback<DummyProductResponse>() {
            @Override
            public void onResponse(Call<DummyProductResponse> call, Response<DummyProductResponse> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    future.set(new LoadResult.Error<>(new Exception("HTTP " + response.code())));
                    return;
                }

                DummyProductResponse body = response.body();
                List<DummyProduct> products = body.getProducts();

                Integer prevKey = page == 0 ? null : page - 1;
                boolean reachedEnd = body.getSkip() + body.getLimit() >= body.getTotal();
                Integer nextKey = reachedEnd ? null : page + 1;

                future.set(new LoadResult.Page<>(products, prevKey, nextKey));
            }

            @Override
            public void onFailure(Call<DummyProductResponse> call, Throwable throwable) {
                Log.e(TAG, "Paging request failed", throwable);
                future.set(new LoadResult.Error<>(throwable));
            }
        });

        return future;
    }

    @Nullable
    @Override
    public Integer getRefreshKey(@NonNull PagingState<Integer, DummyProduct> state) {
        Integer anchorPosition = state.getAnchorPosition();
        if (anchorPosition == null) {
            return null;
        }

        LoadResult.Page<Integer, DummyProduct> closestPage = state.closestPageToPosition(anchorPosition);
        if (closestPage == null) {
            return null;
        }

        if (closestPage.getPrevKey() != null) {
            return closestPage.getPrevKey() + 1;
        }

        if (closestPage.getNextKey() != null) {
            return closestPage.getNextKey() - 1;
        }

        return null;
    }
}
