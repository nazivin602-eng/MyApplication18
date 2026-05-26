package com.example.myapplication.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import com.example.myapplication.utils.EmailValidator;

public class SignUpActivity extends AppCompatActivity {

    private EditText emailInput;
    private EditText passwordInput;
    private CheckBox showPasswordCheckbox;
    private CheckBox agreeCheckbox;
    private Button registerButton;
    private TextView privacyPolicyLink;
    private TextView signInLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        initViews();
        setupListeners();
    }

    private void initViews() {
        emailInput = findViewById(R.id.email_input);
        passwordInput = findViewById(R.id.password_input);
        showPasswordCheckbox = findViewById(R.id.show_password_checkbox);
        agreeCheckbox = findViewById(R.id.agree_checkbox);
        registerButton = findViewById(R.id.register_button);
        privacyPolicyLink = findViewById(R.id.privacy_policy_link);
        signInLink = findViewById(R.id.sign_in_link);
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

        registerButton.setOnClickListener(v -> validateAndRegister());

        privacyPolicyLink.setOnClickListener(v -> openPrivacyPolicy());

        signInLink.setOnClickListener(v -> {
            startActivity(new Intent(this, SignInActivity.class));
            finish();
        });
    }

    private void validateAndRegister() {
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
            showErrorDialog("Ошибка", "Некорректный формат email");
            return;
        }

        if (!agreeCheckbox.isChecked()) {
            showErrorDialog("Ошибка", "Необходимо согласиться с Условиями и политикой конфиденциальности");
            return;
        }

        // Успешная регистрация
        Toast.makeText(this, "Регистрация успешна!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, HomeActivity.class));
        finish();
    }

    private void openPrivacyPolicy() {
        // Открываем PDF или HTML с политикой конфиденциальности
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("https://your-privacy-policy-url.com"));
        startActivity(intent);
    }

    private void showErrorDialog(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}