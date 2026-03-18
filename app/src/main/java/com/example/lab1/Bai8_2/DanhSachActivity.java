package com.example.lab1.Bai8_2;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

import java.util.ArrayList;

public class DanhSachActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danhsach8_2);

        listView = findViewById(R.id.listView);

        ArrayList<NhanVien> ds =
                (ArrayList<NhanVien>) getIntent().getSerializableExtra("ds");

        NhanVienAdapter adapter = new NhanVienAdapter(this, ds);
        listView.setAdapter(adapter);
    }
}