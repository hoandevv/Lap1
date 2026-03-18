package com.example.lab1.Bai7_2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

public class Bai7_2Activity extends AppCompatActivity {

    EditText edta, edtb, edtc;
    Button btnGiai, btnXoa;
    TextView txtKQ;

    ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai7_2);

        edta = findViewById(R.id.edta);
        edtb = findViewById(R.id.edtb);
        edtc = findViewById(R.id.edtc);
        btnGiai = findViewById(R.id.btnGiai);
        btnXoa = findViewById(R.id.btnXoa);
        txtKQ = findViewById(R.id.txtKQ);

        // nhận kết quả trả về
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        String kq = result.getData().getStringExtra("kq");
                        txtKQ.setText(kq);
                    }
                }
        );

        btnGiai.setOnClickListener(v -> {
            try {
                double a = Double.parseDouble(edta.getText().toString());
                double b = Double.parseDouble(edtb.getText().toString());
                double c = Double.parseDouble(edtc.getText().toString());

                Intent intent = new Intent(this, KetQuaActivity.class);
                intent.putExtra("a", a);
                intent.putExtra("b", b);
                intent.putExtra("c", c);

                launcher.launch(intent);

            } catch (Exception e) {
                Toast.makeText(this, "Nhập sai dữ liệu", Toast.LENGTH_SHORT).show();
            }
        });

        btnXoa.setOnClickListener(v -> {
            edta.setText("");
            edtb.setText("");
            edtc.setText("");
            txtKQ.setText("");
            Toast.makeText(this, "Đã xóa", Toast.LENGTH_SHORT).show();
        });
    }
}