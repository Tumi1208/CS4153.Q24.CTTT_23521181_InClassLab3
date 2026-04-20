package com.example.lab3.common;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.lab3.R;

import java.util.ArrayList;
import java.util.List;

public class SimplePhotoAdapter extends RecyclerView.Adapter<SimplePhotoAdapter.PhotoViewHolder> {
    private final List<SimplePhotoItem> items = new ArrayList<>();

    public void updateItems(List<SimplePhotoItem> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PhotoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_simple_photo, parent, false);
        return new PhotoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PhotoViewHolder holder, int position) {
        SimplePhotoItem item = items.get(position);
        holder.textTitle.setText(item.getTitle());
        holder.textSubtitle.setText(item.getSubtitle());

        Glide.with(holder.imagePhoto.getContext())
                .load(item.getImageUrl())
                .centerCrop()
                .into(holder.imagePhoto);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class PhotoViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imagePhoto;
        private final TextView textTitle;
        private final TextView textSubtitle;

        PhotoViewHolder(@NonNull View itemView) {
            super(itemView);
            imagePhoto = itemView.findViewById(R.id.imagePhoto);
            textTitle = itemView.findViewById(R.id.textTitle);
            textSubtitle = itemView.findViewById(R.id.textSubtitle);
        }
    }
}
