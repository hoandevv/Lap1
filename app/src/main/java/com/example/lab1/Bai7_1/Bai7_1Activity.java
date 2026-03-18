package com.example.lab1.Bai7_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

public class Bai7_1Activity extends AppCompatActivity {
    EditText edta, edtb;
    Button btnGiai, btnXoa;
    TextView txtKQ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bai7_1);
        // Ánh xạ view
        edta = findViewById(R.id.edta);
        edtb = findViewById(R.id.edtb);
        btnGiai = findViewById(R.id.btnGiai);
        btnXoa = findViewById(R.id.btnXoa);
        txtKQ = findViewById(R.id.txtKQ);

        // Xử lý sự kiện
        btnGiai.setOnClickListener(v -> {

            String aStr = edta.getText().toString();
            String bStr = edtb.getText().toString();

            if (aStr.isEmpty() || bStr.isEmpty()) {
                Toast.makeText(this, "Nhập đủ a và b", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(Bai7_1Activity.this, KetQuaActivity.class);
            intent.putExtra("a", aStr);
            intent.putExtra("b", bStr);

            startActivity(intent);
        });
        btnXoa.setOnClickListener(v -> {
            edta.setText("");
            edtb.setText("");
            txtKQ.setText("");
            Toast.makeText(this, "Đã xóa dữ liệu", Toast.LENGTH_SHORT).show();
        });
    }
}