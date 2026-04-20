package com.example.lab3.retrofit;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab3.R;
import com.example.lab3.common.SimplePhotoAdapter;
import com.example.lab3.common.SimplePhotoItem;
import com.example.lab3.network.NetworkClients;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RetrofitCodelabActivity extends AppCompatActivity {
    private static final String TAG = "RetrofitCodelab";

    private ProgressBar progressBar;
    private TextView textStatus;
    private SimplePhotoAdapter adapter;
    private final MarsApiService marsApiService = NetworkClients.createMarsApiService();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_retrofit_codelab);

        progressBar = findViewById(R.id.progressBar);
        textStatus = findViewById(R.id.textStatus);

        RecyclerView recyclerViewPhotos = findViewById(R.id.recyclerViewPhotos);
        recyclerViewPhotos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SimplePhotoAdapter();
        recyclerViewPhotos.setAdapter(adapter);

        loadMarsPhotos();
    }

    private void loadMarsPhotos() {
        progressBar.setVisibility(View.VISIBLE);
        textStatus.setText(R.string.retrofit_loading_message);

        marsApiService.getPhotos().enqueue(new Callback<List<MarsPhoto>>() {
            @Override
            public void onResponse(Call<List<MarsPhoto>> call, Response<List<MarsPhoto>> response) {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    List<SimplePhotoItem> items = new ArrayList<>();
                    for (MarsPhoto photo : response.body()) {
                        items.add(new SimplePhotoItem(
                                getString(R.string.mars_photo_title, photo.getId()),
                                photo.getImageUrl(),
                                photo.getImageUrl()
                        ));
                    }

                    adapter.updateItems(items);
                    textStatus.setText(getString(R.string.retrofit_codelab_success, items.size()));
                } else {
                    textStatus.setText(getString(R.string.http_error_format, response.code()));
                }
            }

            @Override
            public void onFailure(Call<List<MarsPhoto>> call, Throwable throwable) {
                progressBar.setVisibility(View.GONE);
                textStatus.setText(R.string.retrofit_error_message);
                Log.e(TAG, "Mars photo request failed", throwable);
            }
        });
    }
}
