package com.example.lab3.paging;

import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.ListenableFuturePagingSource;
import androidx.paging.PagingState;

import com.example.lab3.network.NetworkClients;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GithubRepoPagingSource extends ListenableFuturePagingSource<Integer, GithubRepo> {
    private static final int STARTING_PAGE_INDEX = 1;
    private static final int NETWORK_PAGE_SIZE = 20;

    private final GithubApiService apiService = NetworkClients.createGithubApiService();
    private final String query;

    public GithubRepoPagingSource(String query) {
        this.query = TextUtils.isEmpty(query) ? "Android" : query.trim();
    }

    @NonNull
    @Override
    public ListenableFuture<LoadResult<Integer, GithubRepo>> loadFuture(@NonNull LoadParams<Integer> params) {
        int page = params.getKey() == null ? STARTING_PAGE_INDEX : params.getKey();
        SettableFuture<LoadResult<Integer, GithubRepo>> future = SettableFuture.create();

        apiService.searchRepositories(query, "stars", page, NETWORK_PAGE_SIZE)
                .enqueue(new Callback<GithubRepoSearchResponse>() {
                    @Override
                    public void onResponse(
                            Call<GithubRepoSearchResponse> call,
                            Response<GithubRepoSearchResponse> response
                    ) {
                        if (!response.isSuccessful() || response.body() == null) {
                            future.set(new LoadResult.Error<>(new Exception("HTTP " + response.code())));
                            return;
                        }

                        GithubRepoSearchResponse body = response.body();
                        List<GithubRepo> repos = body.getItems();
                        Integer prevKey = page == STARTING_PAGE_INDEX ? null : page - 1;
                        boolean reachedEnd = repos.isEmpty()
                                || page * NETWORK_PAGE_SIZE >= body.getTotalCount();
                        Integer nextKey = reachedEnd ? null : page + 1;

                        future.set(new LoadResult.Page<>(repos, prevKey, nextKey));
                    }

                    @Override
                    public void onFailure(Call<GithubRepoSearchResponse> call, Throwable throwable) {
                        future.set(new LoadResult.Error<>(throwable));
                    }
                });

        return future;
    }

    @Nullable
    @Override
    public Integer getRefreshKey(@NonNull PagingState<Integer, GithubRepo> state) {
        Integer anchorPosition = state.getAnchorPosition();
        if (anchorPosition == null) {
            return null;
        }

        LoadResult.Page<Integer, GithubRepo> anchorPage = state.closestPageToPosition(anchorPosition);
        if (anchorPage == null) {
            return null;
        }

        if (anchorPage.getPrevKey() != null) {
            return anchorPage.getPrevKey() + 1;
        }

        if (anchorPage.getNextKey() != null) {
            return anchorPage.getNextKey() - 1;
        }

        return null;
    }
}
