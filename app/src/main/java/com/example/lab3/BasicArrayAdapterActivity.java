package com.example.lab3;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BasicArrayAdapterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_array_adapter);

        setupSimpleList();
    }

    private void setupSimpleList() {
        ListView listViewBasic = findViewById(R.id.listViewBasic);
        String[] items = getResources().getStringArray(R.array.basic_list_items);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );

        listViewBasic.setAdapter(adapter);
        listViewBasic.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, items[position], Toast.LENGTH_SHORT).show()
        );
    }
}
