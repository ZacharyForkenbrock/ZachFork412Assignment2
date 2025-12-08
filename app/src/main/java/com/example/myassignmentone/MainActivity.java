package com.example.myassignmentone;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    public static final String ACTION_VIEW_CHALLENGES =
            "com.example.intentsdemo.ACTION_VIEW_CHALLENGES";

    private static final String CUSTOM_PERMISSION = "com.example.myassignmentone.MSE412";
    private static final int PERMISSION_REQUEST_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Request permission on startup
        requestCustomPermission();

        TextView tvName = findViewById(R.id.tvName);
        TextView tvStudentId = findViewById(R.id.tvStudentId);
        tvName.setText(getString(R.string.full_name));
        tvStudentId.setText(getString(R.string.student_id));

        Button btnExplicit = findViewById(R.id.btnExplicit);
        Button btnImplicit = findViewById(R.id.btnImplicit);
        Button btnImage = findViewById(R.id.btn_image);

        // Explicit intent button → checks permission first
        btnExplicit.setOnClickListener(v -> launchSecondActivityIfPermitted());

        // Implicit intent button → checks permission first
        btnImplicit.setOnClickListener(v -> launchSecondActivityImplicitIfPermitted());

        // Image button → no permission required
        btnImage.setOnClickListener(v -> {
            Intent explicit = new Intent(MainActivity.this, ActivityImage.class);
            startActivity(explicit);
            
        });
    }

    private void launchSecondActivityIfPermitted() {
        if (ContextCompat.checkSelfPermission(this, CUSTOM_PERMISSION) == PackageManager.PERMISSION_GRANTED) {
            startActivity(new Intent(MainActivity.this, SecondActivity.class));
        } else {
            requestCustomPermission();
        }
    }

    private void launchSecondActivityImplicitIfPermitted() {
        if (ContextCompat.checkSelfPermission(this, CUSTOM_PERMISSION) == PackageManager.PERMISSION_GRANTED) {
            Intent implicit = new Intent(ACTION_VIEW_CHALLENGES)
                    .setClassName(getPackageName(), "com.example.myassignmentone.SecondActivity");
            implicit.addCategory(Intent.CATEGORY_DEFAULT);
            startActivity(implicit);
        } else {
            requestCustomPermission();
        }
    }

    private void requestCustomPermission() {
        if (ContextCompat.checkSelfPermission(this, CUSTOM_PERMISSION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{CUSTOM_PERMISSION},
                    PERMISSION_REQUEST_CODE
            );
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permission granted! You can now view challenges.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Permission denied. Cannot view challenges.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
