package com.example.lab3.paging;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.LoadState;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab3.R;

public class PagingCodelabActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paging_codelab);

        ProgressBar progressBar = findViewById(R.id.progressBar);
        TextView textStatus = findViewById(R.id.textStatus);
        EditText editQuery = findViewById(R.id.editQuery);
        Button buttonSearch = findViewById(R.id.buttonSearch);
        Button buttonRefresh = findViewById(R.id.buttonRefresh);
        RecyclerView recyclerViewPagedProducts = findViewById(R.id.recyclerViewPagedProducts);
        recyclerViewPagedProducts.setLayoutManager(new LinearLayoutManager(this));

        PagingProductsViewModel viewModel = new ViewModelProvider(this).get(PagingProductsViewModel.class);
        editQuery.setText(viewModel.getCurrentQuery());

        GithubRepoPagingAdapter adapter = new GithubRepoPagingAdapter();
        recyclerViewPagedProducts.setAdapter(adapter);
        adapter.addLoadStateListener(loadStates -> {
            LoadState refreshState = loadStates.getRefresh();
            boolean isLoading = refreshState instanceof LoadState.Loading;
            progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);

            if (refreshState instanceof LoadState.Error) {
                Throwable error = ((LoadState.Error) refreshState).getError();
                textStatus.setText(getString(
                        R.string.github_repo_error_format,
                        error.getMessage()
                ));
            } else if (refreshState instanceof LoadState.NotLoading) {
                if (adapter.getItemCount() == 0) {
                    textStatus.setText(R.string.github_repo_empty_message);
                } else {
                    textStatus.setText(getString(
                            R.string.paging_codelab_loaded_message,
                            viewModel.getCurrentQuery()
                    ));
                }
            } else {
                textStatus.setText(R.string.github_repo_loading_message);
            }

            return null;
        });

        buttonSearch.setOnClickListener(view -> {
            progressBar.setVisibility(View.VISIBLE);
            textStatus.setText(R.string.github_repo_loading_message);
            viewModel.search(editQuery.getText().toString());
        });

        buttonRefresh.setOnClickListener(view -> {
            progressBar.setVisibility(View.VISIBLE);
            textStatus.setText(R.string.github_repo_loading_message);
            adapter.refresh();
        });

        viewModel.getProducts().observe(this, pagingData ->
                adapter.submitData(getLifecycle(), pagingData)
        );
    }
}
