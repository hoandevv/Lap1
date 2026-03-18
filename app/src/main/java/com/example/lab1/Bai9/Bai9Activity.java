package com.example.lab1.Bai9;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

public class Bai9Activity extends AppCompatActivity {

    EditText edtTen, edtMoTa;
    RadioButton radNam;
    CheckBox chkVB2;
    Button btnXem, btnHuy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai9);

        edtTen = findViewById(R.id.edtTen);
        edtMoTa = findViewById(R.id.edtMoTa);
        radNam = findViewById(R.id.radNam);
        chkVB2 = findViewById(R.id.chkVB2);
        btnXem = findViewById(R.id.btnXem);
        btnHuy = findViewById(R.id.btnHuy);

        btnXem.setOnClickListener(v -> {
            Intent i = new Intent(this, HienThiActivity.class);
            i.putExtra("ten", edtTen.getText().toString());
            i.putExtra("gt", radNam.isChecked() ? "Nam" : "Nữ");
            i.putExtra("vb2", chkVB2.isChecked() ? "Có VB2" : "Không VB2");
            i.putExtra("mota", edtMoTa.getText().toString());
            startActivity(i);
        });

        btnHuy.setOnClickListener(v -> {
            edtTen.setText("");
            edtMoTa.setText("");
            chkVB2.setChecked(false);
            radNam.setChecked(true);
        });
    }
}