package com.example.lab3.paging;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.lab3.R;
import com.example.lab3.ownapi.DummyProduct;

import java.util.Locale;

public class PagingProductAdapter extends PagingDataAdapter<DummyProduct, PagingProductAdapter.ProductViewHolder> {
    public PagingProductAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<DummyProduct> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<DummyProduct>() {
                @Override
                public boolean areItemsTheSame(@NonNull DummyProduct oldItem, @NonNull DummyProduct newItem) {
                    return oldItem.getId() == newItem.getId();
                }

                @Override
                public boolean areContentsTheSame(@NonNull DummyProduct oldItem, @NonNull DummyProduct newItem) {
                    return oldItem.getTitle().equals(newItem.getTitle())
                            && oldItem.getThumbnail().equals(newItem.getThumbnail());
                }
            };

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_simple_photo, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        DummyProduct item = getItem(position);
        if (item != null) {
            holder.textTitle.setText(item.getTitle());
            holder.textSubtitle.setText(String.format(
                    Locale.US,
                    "Category: %s • Price: $%.2f",
                    item.getCategory(),
                    item.getPrice()
            ));

            Glide.with(holder.imagePhoto.getContext())
                    .load(item.getThumbnail())
                    .centerCrop()
                    .into(holder.imagePhoto);
        }
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imagePhoto;
        private final TextView textTitle;
        private final TextView textSubtitle;

        ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            imagePhoto = itemView.findViewById(R.id.imagePhoto);
            textTitle = itemView.findViewById(R.id.textTitle);
            textSubtitle = itemView.findViewById(R.id.textSubtitle);
        }
    }
}
