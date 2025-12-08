package com.example.camera;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class details extends AppCompatActivity {
    private int age;
    private String name,address,gender;
    private TextView textView;
    private ImageView iv;
    private Button exit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_details);
        textView=findViewById(R.id.textView);
        exit=findViewById(R.id.exit);
        iv=findViewById(R.id.imageView);
        name = getIntent().getStringExtra("name");
        address = getIntent().getStringExtra("address");
        age = getIntent().getIntExtra("age", -1);
        gender = getIntent().getStringExtra("gender");
        String allDetails = "Name: " + name +
                "\nAddress: " + address +
                "\nAge: " + age +
                "\nGender: " + gender;

        textView.setText(allDetails);
        byte[] imageBytes = getIntent().getByteArrayExtra("photo");

        if (imageBytes != null) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            iv.setImageBitmap(bitmap);
        }

        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                System.exit(0);
            }
        });
    }
        };
