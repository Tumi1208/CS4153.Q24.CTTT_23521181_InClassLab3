package com.example.lab3.paging;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab3.R;

public class PagingSetupAdapter extends PagingDataAdapter<LocalPagingItem, PagingSetupAdapter.SetupViewHolder> {
    public PagingSetupAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<LocalPagingItem> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<LocalPagingItem>() {
                @Override
                public boolean areItemsTheSame(@NonNull LocalPagingItem oldItem, @NonNull LocalPagingItem newItem) {
                    return oldItem.getId() == newItem.getId();
                }

                @Override
                public boolean areContentsTheSame(@NonNull LocalPagingItem oldItem, @NonNull LocalPagingItem newItem) {
                    return oldItem.getTitle().equals(newItem.getTitle())
                            && oldItem.getSubtitle().equals(newItem.getSubtitle());
                }
            };

    @NonNull
    @Override
    public SetupViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_paging_setup, parent, false);
        return new SetupViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SetupViewHolder holder, int position) {
        LocalPagingItem item = getItem(position);
        if (item != null) {
            holder.textTitle.setText(item.getTitle());
            holder.textSubtitle.setText(item.getSubtitle());
        }
    }

    static class SetupViewHolder extends RecyclerView.ViewHolder {
        private final TextView textTitle;
        private final TextView textSubtitle;

        SetupViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.textTitle);
            textSubtitle = itemView.findViewById(R.id.textSubtitle);
        }
    }
}
