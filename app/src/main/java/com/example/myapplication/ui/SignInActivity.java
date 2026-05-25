package com.example.myapplication.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import com.example.myapplication.utils.EmailValidator;

public class SignInActivity extends AppCompatActivity {

    private EditText emailInput;
    private EditText passwordInput;
    private CheckBox showPasswordCheckbox;
    private Button signInButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        initViews();
        setupListeners();
    }

    private void initViews() {
        emailInput = findViewById(R.id.email_input);
        passwordInput = findViewById(R.id.password_input);
        showPasswordCheckbox = findViewById(R.id.show_password_checkbox);
        signInButton = findViewById(R.id.sign_in_button);
    }

    private void setupListeners() {
        showPasswordCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                passwordInput.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            } else {
                passwordInput.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            passwordInput.setSelection(passwordInput.getText().length());
        });

        signInButton.setOnClickListener(v -> validateAndSignIn());
    }

    private void validateAndSignIn() {
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString();

        if (!EmailValidator.isNotEmpty(email)) {
            showErrorDialog("Ошибка", "Поле Email не может быть пустым");
            return;
        }

        if (!EmailValidator.isNotEmpty(password)) {
            showErrorDialog("Ошибка", "Поле Пароль не может быть пустым");
            return;
        }

        if (!EmailValidator.isValidEmail(email)) {
            showErrorDialog("Ошибка", "Некорректный формат email.\n" +
                    "Email должен соответствовать формату: name@domenname.ru\n" +
                    "Имя и домен: только маленькие буквы и цифры\n" +
                    "Домен верхнего уровня: более 2 символов");
            return;
        }

        // Успешная авторизация
        Toast.makeText(this, "Вход выполнен успешно!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, HomeActivity.class));
        finish();
    }

    private void showErrorDialog(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}