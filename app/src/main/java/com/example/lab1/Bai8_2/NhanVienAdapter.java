package com.example.lab1.Bai8_2;


import android.app.Activity;
import android.view.*;
import android.widget.*;

import com.example.lab1.R;

import java.util.ArrayList;

public class NhanVienAdapter extends ArrayAdapter<NhanVien> {

    Activity context;
    ArrayList<NhanVien> list;

    public NhanVienAdapter(Activity context, ArrayList<NhanVien> list) {
        super(context, R.layout.item_nhanvien, list);
        this.context = context;
        this.list = list;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        LayoutInflater inflater = context.getLayoutInflater();
        View row = inflater.inflate(R.layout.item_nhanvien, null);

        ImageView img = row.findViewById(R.id.img);
        TextView txt = row.findViewById(R.id.txt);

        NhanVien nv = list.get(position);

        img.setImageResource(nv.hinh);
        txt.setText(nv.ten + " - " + nv.gioiTinh + " - " + nv.que);

        return row;
    }
}