package com.example.lab3.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.ListenableFuturePagingSource;
import androidx.paging.PagingState;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;

import java.util.ArrayList;
import java.util.List;

public class LocalPagingSource extends ListenableFuturePagingSource<Integer, LocalPagingItem> {
    private static final int TOTAL_ITEMS = 120;
    private final List<LocalPagingItem> allItems = createItems();

    @NonNull
    @Override
    public ListenableFuture<LoadResult<Integer, LocalPagingItem>> loadFuture(@NonNull LoadParams<Integer> params) {
        try {
            int page = params.getKey() == null ? 0 : params.getKey();
            int loadSize = params.getLoadSize();
            int startIndex = page * loadSize;

            if (startIndex >= allItems.size()) {
                return Futures.immediateFuture(
                        new LoadResult.Page<>(new ArrayList<>(), page == 0 ? null : page - 1, null)
                );
            }

            int endIndex = Math.min(startIndex + loadSize, allItems.size());
            List<LocalPagingItem> pageItems = allItems.subList(startIndex, endIndex);

            Integer prevKey = page == 0 ? null : page - 1;
            Integer nextKey = endIndex >= allItems.size() ? null : page + 1;

            return Futures.immediateFuture(new LoadResult.Page<>(pageItems, prevKey, nextKey));
        } catch (Exception exception) {
            return Futures.immediateFuture(new LoadResult.Error<>(exception));
        }
    }

    @Nullable
    @Override
    public Integer getRefreshKey(@NonNull PagingState<Integer, LocalPagingItem> state) {
        Integer anchorPosition = state.getAnchorPosition();
        if (anchorPosition == null) {
            return null;
        }

        LoadResult.Page<Integer, LocalPagingItem> closestPage = state.closestPageToPosition(anchorPosition);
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

    private List<LocalPagingItem> createItems() {
        List<LocalPagingItem> items = new ArrayList<>();

        for (int i = 1; i <= TOTAL_ITEMS; i++) {
            items.add(new LocalPagingItem(
                    i,
                    "Local paging item " + i,
                    "This row comes from the Paging setup exercise."
            ));
        }

        return items;
    }
}
