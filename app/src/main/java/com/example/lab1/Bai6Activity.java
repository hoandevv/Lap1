package com.example.lab1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Bai6Activity extends AppCompatActivity {

    EditText edtEmail, edtPass;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai6);

        edtEmail = findViewById(R.id.edtEmail);
        edtPass = findViewById(R.id.edtPass);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String email = edtEmail.getText().toString();
            String pass = edtPass.getText().toString();

            if(email.isEmpty()) {
                edtEmail.setError("This field is required");
                return;
            }

            if(pass.isEmpty()) {
                edtPass.setError("This field is required");
                return;
            }

            Toast.makeText(this,
                    "Login thành công",
                    Toast.LENGTH_SHORT).show();
        });
    }
}