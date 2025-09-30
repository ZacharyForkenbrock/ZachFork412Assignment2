package com.example.myassignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        ListView list = findViewById(R.id.listChallenges);

        String[] challenges = new String[]{
                "Uploading projects to GitHub",
                "Not running out of battery before finish",
                "Coding on Android Studio",
                "Waiting for app to run",
                "Backward compatibility across Android versions"
        };

        list.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, challenges));

        Button btnMain = findViewById(R.id.btnMain);
        btnMain.setOnClickListener(v -> {
            Intent backToMain = new Intent(SecondActivity.this, MainActivity.class);
            backToMain.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(backToMain);
        });
    }
}