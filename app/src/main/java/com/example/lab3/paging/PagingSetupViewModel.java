package com.example.lab3.paging;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingLiveData;

public class PagingSetupViewModel extends ViewModel {
    public static final String DEFAULT_QUERY = "Android";

    private final LiveData<PagingData<GithubRepo>> pagingItems;

    public PagingSetupViewModel() {
        Pager<Integer, GithubRepo> pager = new Pager<>(
                new PagingConfig(20, 20, false),
                () -> new GithubRepoPagingSource(DEFAULT_QUERY)
        );

        pagingItems = PagingLiveData.cachedIn(PagingLiveData.getLiveData(pager), this);
    }

    public LiveData<PagingData<GithubRepo>> getPagingItems() {
        return pagingItems;
    }
}
