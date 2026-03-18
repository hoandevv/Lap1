package com.example.lab1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Bai4Activity extends AppCompatActivity {
    EditText edtUser, edtPass;
    CheckBox cbRemember;
    Button btnLogin;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bai4);

        edtUser = findViewById(R.id.edtUser);
        edtPass = findViewById(R.id.edtPass);
        cbRemember = findViewById(R.id.cbRemember);
        btnLogin = findViewById(R.id.btnLogin);

        preferences = getSharedPreferences("dataLogin", MODE_PRIVATE);

        // Load dữ liệu đã lưu
        edtUser.setText(preferences.getString("user", ""));
        edtPass.setText(preferences.getString("pass", ""));
        cbRemember.setChecked(preferences.getBoolean("remember", false));

        btnLogin.setOnClickListener(v -> {
            String user = edtUser.getText().toString();
            String pass = edtPass.getText().toString();

            if(user.equals("admin") && pass.equals("123")) {
                Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();

                if(cbRemember.isChecked()) {
                    SharedPreferences.Editor editor = preferences.edit();
                    editor.putString("user", user);
                    editor.putString("pass", pass);
                    editor.putBoolean("remember", true);
                    editor.apply();
                }
            } else {
                Toast.makeText(this, "Đăng nhập thất bại", Toast.LENGTH_SHORT).show();
            }
        });
    }
}