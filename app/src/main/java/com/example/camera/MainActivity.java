package com.example.camera;

import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Button btntake, go;
    private EditText name, address;
    private Spinner spinnerAge;
    private RadioButton male, female;

    private byte[] imageBytes;  // <-- FIXED (correct place)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btntake = findViewById(R.id.takepicture);
        spinnerAge = findViewById(R.id.spinner_age);
        name = findViewById(R.id.name);
        address = findViewById(R.id.address);
        go = findViewById(R.id.gobtn);
        male = findViewById(R.id.ma);
        female = findViewById(R.id.fe);

        // Age List
        List<Integer> ageList = new ArrayList<>();
        for (int i = 14; i <= 17; i++) {
            ageList.add(i);
        }

        ArrayAdapter<Integer> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                ageList
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAge.setAdapter(adapter);

        // TAKE PHOTO
        btntake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, 0);
            }
        });

        // GO BUTTON
        go.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String userName = name.getText().toString();
                String userAddress = address.getText().toString();
                int userAge = (int) spinnerAge.getSelectedItem();
                String gender = male.isChecked() ? "Male" : "Female";

                // CREATE INTENT HERE (FIX)
                Intent intent = new Intent(MainActivity.this, details.class);
                intent.putExtra("name", userName);
                intent.putExtra("address", userAddress);
                intent.putExtra("age", userAge);
                intent.putExtra("gender", gender);

                // Add image if taken
                if (imageBytes != null) {
                    intent.putExtra("photo", imageBytes);
                }

                startActivity(intent);
                System.exit(0);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 0 && resultCode == RESULT_OK && data != null) {

            Bundle bundle = data.getExtras();
            android.graphics.Bitmap bitmap = (android.graphics.Bitmap) bundle.get("data");

            // Convert bitmap to byte array
            java.io.ByteArrayOutputStream stream = new java.io.ByteArrayOutputStream();
            bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 90, stream);
            imageBytes = stream.toByteArray();
        }
    }
}
