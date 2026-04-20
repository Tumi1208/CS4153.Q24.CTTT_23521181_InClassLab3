package com.example.lab3.retrofit;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab3.R;
import com.example.lab3.network.NetworkClients;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RetrofitSetupActivity extends AppCompatActivity {
    private static final String TAG = "RetrofitSetup";

    private ProgressBar progressBar;
    private TextView textStatus;
    private TextView textDetails;
    private final MarsApiService marsApiService = NetworkClients.createMarsApiService();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_retrofit_setup);

        progressBar = findViewById(R.id.progressBar);
        textStatus = findViewById(R.id.textStatus);
        textDetails = findViewById(R.id.textDetails);
        Button buttonReload = findViewById(R.id.buttonReload);

        buttonReload.setOnClickListener(view -> loadPhotoCount());

        loadPhotoCount();
    }

    private void loadPhotoCount() {
        progressBar.setVisibility(View.VISIBLE);
        textStatus.setText(R.string.retrofit_loading_message);
        textDetails.setText(R.string.retrofit_setup_hint);

        marsApiService.getPhotos().enqueue(new Callback<List<MarsPhoto>>() {
            @Override
            public void onResponse(Call<List<MarsPhoto>> call, Response<List<MarsPhoto>> response) {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    List<MarsPhoto> photos = response.body();
                    textStatus.setText(getString(R.string.retrofit_setup_success, photos.size()));

                    if (!photos.isEmpty()) {
                        textDetails.setText(getString(
                                R.string.retrofit_setup_first_item,
                                photos.get(0).getId()
                        ));
                    } else {
                        textDetails.setText(R.string.retrofit_empty_message);
                    }
                } else {
                    textStatus.setText(R.string.retrofit_error_message);
                    textDetails.setText(getString(R.string.http_error_format, response.code()));
                }
            }

            @Override
            public void onFailure(Call<List<MarsPhoto>> call, Throwable throwable) {
                progressBar.setVisibility(View.GONE);
                textStatus.setText(R.string.retrofit_error_message);
                textDetails.setText(throwable.getMessage());
                Log.e(TAG, "Retrofit setup request failed", throwable);
            }
        });
    }
}
