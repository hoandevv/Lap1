package com.example.lab1.Bai8_1;


import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

import java.util.ArrayList;

public class Bai8_1Activity extends AppCompatActivity {

    EditText edtTen, edtQue;
    RadioButton radNam, radNu;
    Button btnThem, btnIn;
    TextView txtThongBao;

    ArrayList<String> danhSach = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai8_1);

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

            String item = ten + " - " + gt + " - " + que;
            danhSach.add(item);

            txtThongBao.setText("Thêm thành công: " + ten);
        });

        btnIn.setOnClickListener(v -> {
            Intent intent = new Intent(this, DanhSachActivity.class);
            intent.putStringArrayListExtra("ds", danhSach);
            startActivity(intent);
        });
    }
}