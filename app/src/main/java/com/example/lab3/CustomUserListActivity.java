package com.example.lab3;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class CustomUserListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_user_list);

        setupUserList();
    }

    private void setupUserList() {
        List<User> users = loadUsersFromResources();
        UserAdapter userAdapter = new UserAdapter(this, users);
        ListView listViewUsers = findViewById(R.id.listViewUsers);
        listViewUsers.setAdapter(userAdapter);
    }

    private List<User> loadUsersFromResources() {
        String[] names = getResources().getStringArray(R.array.user_names);
        String[] hometowns = getResources().getStringArray(R.array.user_hometowns);
        List<User> users = new ArrayList<>();
        int count = Math.min(names.length, hometowns.length);

        for (int i = 0; i < count; i++) {
            users.add(new User(names[i], hometowns[i]));
        }

        return users;
    }
}
