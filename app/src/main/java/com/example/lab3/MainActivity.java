package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab3.ownapi.OwnApiProductsActivity;
import com.example.lab3.paging.PagingCodelabActivity;
import com.example.lab3.paging.PagingSetupActivity;
import com.example.lab3.retrofit.RetrofitCodelabActivity;
import com.example.lab3.retrofit.RetrofitSetupActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupButtons();
    }

    private void setupButtons() {
        Button buttonBasicList = findViewById(R.id.buttonBasicList);
        Button buttonCustomList = findViewById(R.id.buttonCustomList);
        Button buttonRetrofitSetup = findViewById(R.id.buttonRetrofitSetup);
        Button buttonRetrofitCodelab = findViewById(R.id.buttonRetrofitCodelab);
        Button buttonOwnApi = findViewById(R.id.buttonOwnApi);
        Button buttonPagingSetup = findViewById(R.id.buttonPagingSetup);
        Button buttonPagingCodelab = findViewById(R.id.buttonPagingCodelab);

        buttonBasicList.setOnClickListener(view ->
                startActivity(new Intent(this, BasicArrayAdapterActivity.class))
        );

        buttonCustomList.setOnClickListener(view ->
                startActivity(new Intent(this, CustomUserListActivity.class))
        );

        buttonRetrofitSetup.setOnClickListener(view ->
                startActivity(new Intent(this, RetrofitSetupActivity.class))
        );

        buttonRetrofitCodelab.setOnClickListener(view ->
                startActivity(new Intent(this, RetrofitCodelabActivity.class))
        );

        buttonOwnApi.setOnClickListener(view ->
                startActivity(new Intent(this, OwnApiProductsActivity.class))
        );

        buttonPagingSetup.setOnClickListener(view ->
                startActivity(new Intent(this, PagingSetupActivity.class))
        );

        buttonPagingCodelab.setOnClickListener(view ->
                startActivity(new Intent(this, PagingCodelabActivity.class))
        );
    }
}
