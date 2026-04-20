package com.example.lab3.paging;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.LoadState;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab3.R;

public class PagingSetupActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paging_setup);

        ProgressBar progressBar = findViewById(R.id.progressBar);
        TextView textStatus = findViewById(R.id.textStatus);
        RecyclerView recyclerViewPagingSetup = findViewById(R.id.recyclerViewPagingSetup);
        recyclerViewPagingSetup.setLayoutManager(new LinearLayoutManager(this));

        GithubRepoPagingAdapter adapter = new GithubRepoPagingAdapter();
        recyclerViewPagingSetup.setAdapter(adapter);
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
                textStatus.setText(getString(
                        R.string.paging_setup_loaded_message,
                        PagingSetupViewModel.DEFAULT_QUERY
                ));
            } else {
                textStatus.setText(R.string.github_repo_loading_message);
            }

            return null;
        });

        PagingSetupViewModel viewModel = new ViewModelProvider(this).get(PagingSetupViewModel.class);
        viewModel.getPagingItems().observe(this, pagingData ->
                adapter.submitData(getLifecycle(), pagingData)
        );
    }
}
