package com.example.lab1.Bai7_2;


import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

public class KetQuaActivity extends AppCompatActivity {

    TextView txtKQ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ket_qua7_2);

        txtKQ = findViewById(R.id.txtKQ);

        double a = getIntent().getDoubleExtra("a", 0);
        double b = getIntent().getDoubleExtra("b", 0);
        double c = getIntent().getDoubleExtra("c", 0);

        String kq;

        if (a == 0) {
            kq = "Không phải PT bậc 2";
        } else {
            double delta = b * b - 4 * a * c;

            if (delta < 0) {
                kq = "Vô nghiệm";
            } else if (delta == 0) {
                double x = -b / (2 * a);
                kq = "Nghiệm kép x = " + x;
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                kq = "x1 = " + x1 + ", x2 = " + x2;
            }
        }

        txtKQ.setText(kq);

        // trả kết quả về Activity trước
        Intent intent = new Intent();
        intent.putExtra("kq", kq);
        setResult(RESULT_OK, intent);
    }
}