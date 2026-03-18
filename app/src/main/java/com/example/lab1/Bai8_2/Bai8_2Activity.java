package com.example.lab1.Bai8_2;


import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

import java.util.ArrayList;
import java.util.Random;

public class Bai8_2Activity extends AppCompatActivity {

    EditText edtTen, edtQue;
    RadioButton radNam, radNu;
    Button btnThem, btnIn;
    TextView txtThongBao;

    ArrayList<NhanVien> danhSach = new ArrayList<>();

    int[] images = {
            R.drawable.a1,
            R.drawable.a2,
            R.drawable.a3
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai8_2);

        edtTen = findViewById(R.id.edtTen);
        edtQue = findViewById(R.id.edtQue);
        radNam = findViewById(R.id.radNam);
        radNu = findViewById(R.id.radNu);
        btnThem = findViewById(R.id.btnThem);
        btnIn = findViewById(R.id.btnIn);
        txtThongBao = findViewById(R.id.txtThongBao);

        btnThem.setOnClickListener(v -> {
            String ten = edtTen.getText().toString();
            String que = edtQue.getText().toString();
            String gt = radNam.isChecked() ? "Nam" : "Nữ";

            int img = images[new Random().nextInt(images.length)];

            danhSach.add(new NhanVien(ten, gt, que, img));

            txtThongBao.setText("Thêm thành công: " + ten);
        });

        btnIn.setOnClickListener(v -> {
            Intent intent = new Intent(this, DanhSachActivity.class);
            intent.putExtra("ds", danhSach);
            startActivity(intent);
        });
    }
}