package com.example.lab1.Bai8;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab1.R;

import java.util.ArrayList;

public class DanhSachActivity extends AppCompatActivity {

    TextView txtDS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danhsach_bai8);

        txtDS = findViewById(R.id.txtDS);

        ArrayList<String> ds = getIntent().getStringArrayListExtra("ds");

        StringBuilder builder = new StringBuilder();

        if(ds != null){
            for(String s : ds){
                builder.append(s).append("\n");
            }
        }

        txtDS.setText(builder.toString());
    }
}