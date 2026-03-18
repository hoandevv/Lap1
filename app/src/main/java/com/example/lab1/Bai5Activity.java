package com.example.lab1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Bai5Activity extends AppCompatActivity {

    Button btnThoat, btnXinChao;
    EditText edtTen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai5);

        btnThoat = findViewById(R.id.btnThoat);
        btnXinChao = findViewById(R.id.btnXinChao);
        edtTen = findViewById(R.id.edtTen);

        btnXinChao.setOnClickListener(v -> {
            String ten = edtTen.getText().toString();
            Toast.makeText(this,
                    "Xin chào bạn: " + ten,
                    Toast.LENGTH_LONG).show();
        });

        btnThoat.setOnClickListener(v -> finish());
    }
}