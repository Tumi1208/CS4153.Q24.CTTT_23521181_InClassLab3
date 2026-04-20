package com.example.lab3.paging;

import android.text.TextUtils;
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

public class GithubRepoPagingAdapter extends PagingDataAdapter<GithubRepo, GithubRepoPagingAdapter.RepoViewHolder> {
    public GithubRepoPagingAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<GithubRepo> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<GithubRepo>() {
                @Override
                public boolean areItemsTheSame(@NonNull GithubRepo oldItem, @NonNull GithubRepo newItem) {
                    return oldItem.getId() == newItem.getId();
                }

                @Override
                public boolean areContentsTheSame(@NonNull GithubRepo oldItem, @NonNull GithubRepo newItem) {
                    return TextUtils.equals(oldItem.getFullName(), newItem.getFullName())
                            && TextUtils.equals(oldItem.getDescription(), newItem.getDescription())
                            && TextUtils.equals(oldItem.getLanguage(), newItem.getLanguage())
                            && TextUtils.equals(oldItem.getHtmlUrl(), newItem.getHtmlUrl())
                            && oldItem.getStars() == newItem.getStars()
                            && oldItem.getForks() == newItem.getForks();
                }
            };

    @NonNull
    @Override
    public RepoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_github_repo, parent, false);
        return new RepoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RepoViewHolder holder, int position) {
        GithubRepo item = getItem(position);
        if (item == null) {
            return;
        }

        holder.textTitle.setText(item.getFullName());

        String language = TextUtils.isEmpty(item.getLanguage())
                ? holder.itemView.getContext().getString(R.string.github_repo_unknown_language)
                : item.getLanguage();
        holder.textMeta.setText(holder.itemView.getContext().getString(
                R.string.github_repo_stats_format,
                language,
                item.getStars(),
                item.getForks()
        ));

        String description = TextUtils.isEmpty(item.getDescription())
                ? holder.itemView.getContext().getString(R.string.github_repo_missing_description)
                : item.getDescription();
        holder.textDescription.setText(description);

        Glide.with(holder.imageAvatar.getContext())
                .load(item.getAvatarUrl())
                .circleCrop()
                .into(holder.imageAvatar);
    }

    static class RepoViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageAvatar;
        private final TextView textTitle;
        private final TextView textMeta;
        private final TextView textDescription;

        RepoViewHolder(@NonNull View itemView) {
            super(itemView);
            imageAvatar = itemView.findViewById(R.id.imageAvatar);
            textTitle = itemView.findViewById(R.id.textTitle);
            textMeta = itemView.findViewById(R.id.textMeta);
            textDescription = itemView.findViewById(R.id.textDescription);
        }
    }
}
