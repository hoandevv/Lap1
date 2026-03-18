package com.example.lab1.Bai8_1;


import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

import java.util.ArrayList;

public class DanhSachActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danhsach_bai8_1);

        listView = findViewById(R.id.listView);

        ArrayList<String> ds = getIntent().getStringArrayListExtra("ds");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                ds
        );

        listView.setAdapter(adapter);
    }
}