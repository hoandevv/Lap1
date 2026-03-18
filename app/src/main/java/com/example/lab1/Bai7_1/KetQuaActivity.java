package com.example.lab1.Bai7_1;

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
        setContentView(R.layout.activity_ket_qua7_1);

        txtKQ = findViewById(R.id.txtKQ);

        // Nhận dữ liệu từ Intent
        Intent intent = getIntent();
        double a = Double.parseDouble(intent.getStringExtra("a"));
        double b = Double.parseDouble(intent.getStringExtra("b"));

        if(a == 0){
            txtKQ.setText("Phương trình vô nghiệm");
        } else {
            double x = -b / a;
            txtKQ.setText("Nghiệm x = " + x);
        }
    }
}