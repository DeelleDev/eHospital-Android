package com.eprog.ehospital.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.eprog.ehospital.R;

public class RegisterActivity extends AppCompatActivity {
    private Button registerBtn,gotoLoginBtn;

    private EditText regName,regPhone,regGmail,regPassword;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        registerBtn = findViewById(R.id.btnRegLogin);
        gotoLoginBtn = findViewById(R.id.btnGotoLogin);
        regName = findViewById(R.id.etRegName);
        regPhone = findViewById(R.id.etRegPhone);
        regGmail = findViewById(R.id.etRegGmail);
        regPassword = findViewById(R.id.etRegPassword);

        registerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fname = regName.getText().toString().trim();
                String fPhone = regPhone.getText().toString().trim();
                String fGmail = regGmail.getText().toString().trim();
                String fPassword = regPassword.getText().toString().trim();
                if (fname.isEmpty() || fPassword.isEmpty() || fGmail.isEmpty() || fPhone.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Будь ласка, заповніть всі поля", Toast.LENGTH_SHORT).show();
                } else if(!isValidEmail(fGmail)){
                    Toast.makeText(RegisterActivity.this, "Некоректна електронная пошта!", Toast.LENGTH_SHORT).show();
                }  else if(!isValidPass(fPassword)){
                    Toast.makeText(RegisterActivity.this, "Некоректний пароль, мінімальний розмір пароля 6 символів!", Toast.LENGTH_SHORT).show();
                } else if(!isValidPhone(fPhone)){
                    Toast.makeText(RegisterActivity.this, "Некоректний номер телефону!", Toast.LENGTH_SHORT).show();
                } else if(!isValidName(fname)){
                } else {
                Toast.makeText(RegisterActivity.this, "Реєстрація успішна", Toast.LENGTH_SHORT).show();
            }
            }
        });

        gotoLoginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                finish();
            }
        });
    }

    private boolean isValidName(String fname) {
        String[] lines = fname.split("\\s");
        if(lines.length <3) Toast.makeText(RegisterActivity.this, "Введіть ПІБ через пробіл!", Toast.LENGTH_SHORT).show();
        else if(lines[0] != null && lines[0].length() < 2) Toast.makeText(RegisterActivity.this, "Закоротке прізвище!", Toast.LENGTH_SHORT).show();
        else if(lines[1] != null && lines[1].length() < 2) Toast.makeText(RegisterActivity.this, "Закоротке ім'я!", Toast.LENGTH_SHORT).show();
        else if(lines[2] != null && lines[2].length() < 4) Toast.makeText(RegisterActivity.this, "Закоротке ім'я по батькові!", Toast.LENGTH_SHORT).show();
        else return true;
        return false;
    }

    public static boolean isValidEmail(CharSequence target) {
        if (TextUtils.isEmpty(target)) {
            return false;
        } else {
            return android.util.Patterns.EMAIL_ADDRESS.matcher(target).matches();
        }
    }
    public static boolean isValidPhone(CharSequence target) {
        if (TextUtils.isEmpty(target)) {
            return false;
        } else {
            return Patterns.PHONE.matcher(target).matches();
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
