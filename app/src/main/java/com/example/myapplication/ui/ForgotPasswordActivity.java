package com.example.myapplication.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import com.example.myapplication.utils.EmailValidator;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText emailInput;
    private Button sendButton;
    private Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        initViews();
        setupListeners();
    }

    private void initViews() {
        emailInput = findViewById(R.id.email_input);
        sendButton = findViewById(R.id.send_button);
        backButton = findViewById(R.id.back_button);
    }

    private void setupListeners() {
        sendButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            if (EmailValidator.isValidEmail(email)) {
                showSuccessDialog();
            } else {
                showErrorDialog("Ошибка", "Введите корректный email");
            }
        });

        backButton.setOnClickListener(v -> {
            startActivity(new Intent(this, SignInActivity.class));
            finish();
        });
    }

    private void showSuccessDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Успешно")
                .setMessage("Код подтверждения отправлен на вашу почту")
                .setPositiveButton("OK", (dialog, which) -> {
                    startActivity(new Intent(this, OTPVerificationActivity.class));
                })
                .show();
    }

    private void showErrorDialog(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}