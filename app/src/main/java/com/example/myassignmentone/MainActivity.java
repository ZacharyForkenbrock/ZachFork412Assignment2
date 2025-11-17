package com.example.myassignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String ACTION_VIEW_CHALLENGES =
            "com.example.intentsdemo.ACTION_VIEW_CHALLENGES";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvName = findViewById(R.id.tvName);
        TextView tvStudentId = findViewById(R.id.tvStudentId);
        tvName.setText(getString(R.string.full_name));
        tvStudentId.setText(getString(R.string.student_id));

        Button btnExplicit = findViewById(R.id.btnExplicit);
        Button btnImplicit = findViewById(R.id.btnImplicit);
        Button Image = findViewById(R.id.btn_image);

        // Explicit button call
        btnExplicit.setOnClickListener(v -> {
            Intent explicit = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(explicit);
        });

        // Implicit button call
        btnImplicit.setOnClickListener(v -> {
            Intent implicit = new Intent(ACTION_VIEW_CHALLENGES).setClassName(/* TODO: provide the application ID. For example: */ getPackageName(), "com.example.myassignmentone.SecondActivity");
            implicit.addCategory(Intent.CATEGORY_DEFAULT);
            startActivity(implicit);
        });

        Image.setOnClickListener(v -> {
            Intent explicit = new Intent(MainActivity.this, ActivityImage.class);
            startActivity(explicit);
        });
    }
}