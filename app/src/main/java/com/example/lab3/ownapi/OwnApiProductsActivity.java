package com.example.lab3.ownapi;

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
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OwnApiProductsActivity extends AppCompatActivity {
    private static final String TAG = "OwnApiProducts";

    private ProgressBar progressBar;
    private TextView textStatus;
    private SimplePhotoAdapter adapter;
    private final DummyJsonApiService dummyJsonApiService = NetworkClients.createDummyJsonApiService();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_own_api_products);

        progressBar = findViewById(R.id.progressBar);
        textStatus = findViewById(R.id.textStatus);

        RecyclerView recyclerViewProducts = findViewById(R.id.recyclerViewProducts);
        recyclerViewProducts.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SimplePhotoAdapter();
        recyclerViewProducts.setAdapter(adapter);

        loadProducts();
    }

    private void loadProducts() {
        progressBar.setVisibility(View.VISIBLE);
        textStatus.setText(R.string.retrofit_loading_message);

        dummyJsonApiService.getProducts(20, 0).enqueue(new Callback<DummyProductResponse>() {
            @Override
            public void onResponse(Call<DummyProductResponse> call, Response<DummyProductResponse> response) {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    DummyProductResponse productResponse = response.body();
                    List<SimplePhotoItem> items = new ArrayList<>();

                    for (DummyProduct product : productResponse.getProducts()) {
                        items.add(new SimplePhotoItem(
                                product.getTitle(),
                                getString(
                                        R.string.own_api_item_subtitle,
                                        product.getCategory(),
                                        formatPrice(product.getPrice())
                                ),
                                product.getThumbnail()
                        ));
                    }

                    adapter.updateItems(items);
                    textStatus.setText(getString(
                            R.string.own_api_success,
                            items.size(),
                            productResponse.getTotal()
                    ));
                } else {
                    textStatus.setText(getString(R.string.http_error_format, response.code()));
                }
            }

            @Override
            public void onFailure(Call<DummyProductResponse> call, Throwable throwable) {
                progressBar.setVisibility(View.GONE);
                textStatus.setText(R.string.retrofit_error_message);
                Log.e(TAG, "DummyJSON request failed", throwable);
            }
        });
    }

    private String formatPrice(double price) {
        return String.format(Locale.US, "$%.2f", price);
    }
}
