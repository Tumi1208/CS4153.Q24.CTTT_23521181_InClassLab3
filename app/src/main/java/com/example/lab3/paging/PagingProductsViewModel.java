package com.example.lab3.paging;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingLiveData;

public class PagingProductsViewModel extends ViewModel {
    public static final String DEFAULT_QUERY = "Android";

    private final MutableLiveData<String> currentQuery = new MutableLiveData<>(DEFAULT_QUERY);
    private final LiveData<PagingData<GithubRepo>> products;

    public PagingProductsViewModel() {
        products = Transformations.switchMap(currentQuery, query -> {
            Pager<Integer, GithubRepo> pager = new Pager<>(
                    new PagingConfig(20, 20, false),
                    () -> new GithubRepoPagingSource(query)
            );

            return PagingLiveData.cachedIn(PagingLiveData.getLiveData(pager), this);
        });
    }

    public LiveData<PagingData<GithubRepo>> getProducts() {
        return products;
    }

    public void search(String query) {
        String cleanedQuery = query == null ? "" : query.trim();
        currentQuery.setValue(cleanedQuery.isEmpty() ? DEFAULT_QUERY : cleanedQuery);
    }

    public String getCurrentQuery() {
        String value = currentQuery.getValue();
        return value == null || value.trim().isEmpty() ? DEFAULT_QUERY : value;
    }
}
