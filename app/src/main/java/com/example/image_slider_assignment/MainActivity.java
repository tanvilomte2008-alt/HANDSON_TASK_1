package com.example.image_slider_assignment;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnShowDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnShowDialog = findViewById(R.id.btnShowDialog);

        btnShowDialog.setOnClickListener(v -> {

            int[] images = {
                    R.drawable.img1,
                    R.drawable.img2,
                    R.drawable.img3
            };

            ImageSliderDialog dialog = new ImageSliderDialog(
                    MainActivity.this,
                    images,
                    2000,
                    true      
            );

            dialog.show();
        });
    }
}