package com.abc.myfirstandroidapp.FormPractice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.abc.myfirstandroidapp.MainActivity;
import com.abc.myfirstandroidapp.R;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText lEmail = findViewById(R.id.lEmail);
        EditText lPass = findViewById(R.id.lPass);
        Button lLogin = findViewById(R.id.lLogin);
        Button goUserList = findViewById(R.id.goUserList);
        TextView registration = findViewById(R.id.registration);


        lLogin.setOnClickListener(v ->{
            String email = lEmail.getText().toString().trim();
            String pass = lPass.getText().toString().trim();



            String value = "Email: " + email + ", Password: " + lPass;

            Toast.makeText(this, value, Toast.LENGTH_SHORT).show();


        });


        registration.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, FormActivity.class);
            startActivity(intent);
        });

        goUserList.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, UserListActivity.class);
            startActivity(intent);
        });

    }
}