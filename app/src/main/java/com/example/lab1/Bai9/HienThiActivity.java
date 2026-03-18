package com.example.lab1.Bai9;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

public class HienThiActivity extends AppCompatActivity {

    TextView txt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hienthi_bai9);

        txt = findViewById(R.id.txt);

        Intent i = getIntent();

        txt.setText(
                "Tên: " + i.getStringExtra("ten") +
                        "\nGiới tính: " + i.getStringExtra("gt") +
                        "\nVB2: " + i.getStringExtra("vb2") +
                        "\nMô tả: " + i.getStringExtra("mota")
        );
    }
}