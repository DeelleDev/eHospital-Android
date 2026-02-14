package com.eprog.ehospital.login;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;

public class LoginActivity extends AppCompatActivity {
    private TextView tvRegister;
    private EditText etLoginGmail,etLoginPassword;
    private Button loginButton;

    private SQLiteDatabase db;
    private SQLiteOpenHelper openHelper;
    private Cursor cursor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        /*!!!*//*
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.putExtra("user", "admin");
        startActivity(intent);*/

        tvRegister = findViewById(R.id.tvRegister);
        etLoginGmail = findViewById(R.id.etLogGmail);
        etLoginPassword = findViewById(R.id.etLoginPassword);
        loginButton = findViewById(R.id.btnLogin);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etLoginGmail.getText().toString().trim();
                String password = etLoginPassword.getText().toString().trim();
                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Введіть логін та пароль!", Toast.LENGTH_SHORT).show();
                } else if(!isValidEmail(email)){
                    Toast.makeText(LoginActivity.this, "Некоректна електронная пошта!", Toast.LENGTH_SHORT).show();
                }  else if(!isValidPass(password)){
                Toast.makeText(LoginActivity.this, "Некоректний пароль, мінімальний розмір пароля 6 символів!", Toast.LENGTH_SHORT).show();
            }else {
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    switch (email) {
                        case "admin@mail.com":
                            intent.putExtra("user", "admin");
                            startActivity(intent);
                            Toast.makeText(getApplicationContext(), "Авторизація успішна", Toast.LENGTH_SHORT).show();
                            break;
                        case "doctor@mail.com":
                            intent.putExtra("user", "doctor");
                            startActivity(intent);
                            Toast.makeText(getApplicationContext(), "Авторизація успішна", Toast.LENGTH_SHORT).show();
                            break;
                        case "patient@mail.com":
                            intent.putExtra("user", "patient");
                            startActivity(intent);
                            Toast.makeText(getApplicationContext(), "Авторизація успішна", Toast.LENGTH_SHORT).show();
                            break;
                        default:
                            Toast.makeText(getApplicationContext(), "Помилка авторизації", Toast.LENGTH_SHORT).show();
                            break;
                    }
                    }
                }

        });



        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this,RegisterActivity.class));
                finish();
            }
        });

    }
    public static boolean isValidEmail(CharSequence target) {
        if (TextUtils.isEmpty(target)) {
            return false;
        } else {
            return android.util.Patterns.EMAIL_ADDRESS.matcher(target).matches();
        }
    }
    public static boolean isValidPass(String target) {
        if (TextUtils.isEmpty(target)) {
            return false;
        } else {
            return target.length() > 6;
        }
    }
}
