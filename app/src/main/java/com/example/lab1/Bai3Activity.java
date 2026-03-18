package com.example.lab1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Bai3Activity extends AppCompatActivity {
    CheckBox cbNam , cbNu, cbKhac;
    Button btnKiemTra;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bai3);
        cbNam = findViewById(R.id.cbNam);
        cbNu = findViewById(R.id.cbNu);
        cbKhac = findViewById(R.id.cbKhac);
        btnKiemTra = findViewById(R.id.btnKiemTra);

        // Toast khi check
        cbNam.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if(isChecked)
                Toast.makeText(this, "Bạn đã check Nam", Toast.LENGTH_SHORT).show();
        });

        btnKiemTra.setOnClickListener(v -> {
            String result = "Bạn chọn: ";

            if(cbNam.isChecked()) result += "Nam ";
            if(cbNu.isChecked()) result += "Nữ ";
            if(cbKhac.isChecked()) result += "Khác ";

            Toast.makeText(this, result, Toast.LENGTH_LONG).show();
        });
    }
}