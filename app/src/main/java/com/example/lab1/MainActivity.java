package com.example.lab1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.Bai7_1.Bai7_1Activity;
import com.example.lab1.Bai7_2.Bai7_2Activity;
import com.example.lab1.Bai8.Bai8Activity;
import com.example.lab1.Bai8_1.Bai8_1Activity;
import com.example.lab1.Bai8_2.Bai8_2Activity;
import com.example.lab1.Bai9.Bai9Activity;

public class MainActivity extends AppCompatActivity {

    private Button btnBai1, btnBai2, btnBai3, btnBai4, btnBai5, btnBai6;
    private Button btnBai7_1, btnBai7_2, btnBai8, btnBai8_1, btnBai8_2, btnBai9;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        initListeners();
    }

    private void initViews() {
        btnBai1 = findViewById(R.id.btnBai1);
        btnBai2 = findViewById(R.id.btnBai2);
        btnBai3 = findViewById(R.id.btnBai3);
        btnBai4 = findViewById(R.id.btnBai4);
        btnBai5 = findViewById(R.id.btnBai5);
        btnBai6 = findViewById(R.id.btnBai6);
        btnBai7_1 = findViewById(R.id.btnBai7_1);
        btnBai7_2 = findViewById(R.id.btnBai7_2);
        btnBai8 = findViewById(R.id.btnBai8);
        btnBai8_1 = findViewById(R.id.btnBai8_1);
        btnBai8_2 = findViewById(R.id.btnBai8_2);
        btnBai9 = findViewById(R.id.btnBai9);
    }

    private void initListeners() {
        if (btnBai1 != null) btnBai1.setOnClickListener(v -> openActivity(Bai1Activity.class));
        if (btnBai2 != null) btnBai2.setOnClickListener(v -> openActivity(Bai2Activity.class));
        if (btnBai3 != null) btnBai3.setOnClickListener(v -> openActivity(Bai3Activity.class));
        if (btnBai4 != null) btnBai4.setOnClickListener(v -> openActivity(Bai4Activity.class));
        if (btnBai5 != null) btnBai5.setOnClickListener(v -> openActivity(Bai5Activity.class));
        if (btnBai6 != null) btnBai6.setOnClickListener(v -> openActivity(Bai6Activity.class));
        if (btnBai7_1 != null) btnBai7_1.setOnClickListener(v -> openActivity(Bai7_1Activity.class));
        if (btnBai7_2 != null) btnBai7_2.setOnClickListener(v -> openActivity(Bai7_2Activity.class));
        if (btnBai8 != null) btnBai8.setOnClickListener(v -> openActivity(Bai8Activity.class));
        if (btnBai8_1 != null) btnBai8_1.setOnClickListener(v -> openActivity(Bai8_1Activity.class));
        if (btnBai8_2 != null) btnBai8_2.setOnClickListener(v -> openActivity(Bai8_2Activity.class));
        if (btnBai9 != null) btnBai9.setOnClickListener(v -> openActivity(Bai9Activity.class));
    }

    private void openActivity(Class<?> activityClass) {
        Intent intent = new Intent(this, activityClass);
        startActivity(intent);
    }
}