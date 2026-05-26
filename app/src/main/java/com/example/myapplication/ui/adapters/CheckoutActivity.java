package com.example.myapplication.ui.adapters;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.example.myapplication.R;
import com.example.myapplication.data.CartManager;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

public class CheckoutActivity extends AppCompatActivity {

    private EditText phoneInput;
    private EditText emailInput;
    private TextView addressText;
    private Button confirmButton;
    private FusedLocationProviderClient fusedLocationClient;
    private static final int LOCATION_PERMISSION_REQUEST = 100;

    public static Intent newIntent(AppCompatActivity activity) {
        return new Intent(activity, CheckoutActivity.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        initViews();
        setupListeners();
        loadUserData();
        checkLocationAndLoadAddress();
    }

    private void initViews() {
        phoneInput = findViewById(R.id.phone_input);
        emailInput = findViewById(R.id.email_input);
        addressText = findViewById(R.id.address_text);
        confirmButton = findViewById(R.id.confirm_button);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
    }

    private void setupListeners() {
        confirmButton.setOnClickListener(v -> showConfirmationDialog());
    }

    private void loadUserData() {

        phoneInput.setText("+7 (123) 456-78-90");
        emailInput.setText("user@example.com");
    }

    private void checkLocationAndLoadAddress() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.getLastLocation()
                    .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                        @Override
                        public void onSuccess(Location location) {
                            if (location != null) {
                                addressText.setText("г. Москва, ул. Тверская, д. 1");
                            } else {
                                loadAddressFromProfile();
                            }
                        }
                    });
        } else {
            loadAddressFromProfile();
            requestLocationPermission();
        }
    }

    private void loadAddressFromProfile() {
        addressText.setText("г. Санкт-Петербург, Невский пр., д. 10");
    }

    private void requestLocationPermission() {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                LOCATION_PERMISSION_REQUEST);
    }

    private void showConfirmationDialog() {
        double totalPrice = CartManager.getInstance().getTotalPrice();

        new AlertDialog.Builder(this)
                .setTitle("Подтверждение заказа")
                .setMessage(String.format("Общая сумма заказа: ₽%.2f\n\nТелефон: %s\nEmail: %s\nАдрес: %s\n\nПодтверждаете заказ?",
                        totalPrice, phoneInput.getText().toString(),
                        emailInput.getText().toString(), addressText.getText().toString()))
                .setPositiveButton("Подтвердить", (dialog, which) -> {
                    processOrder();
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void processOrder() {
        Toast.makeText(this, "Заказ оформлен! Спасибо за покупку!", Toast.LENGTH_LONG).show();

        CartManager.getInstance().clearCart();

        new AlertDialog.Builder(this)
                .setTitle("Заказ оформлен")
                .setMessage("Ваш заказ успешно оформлен!")
                .setPositiveButton("Вернуться к покупкам", (dialog, which) -> {
                    startActivity(HomeActivity.newIntent(this));
                    finish();
                })
                .setCancelable(false)
                .show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                checkLocationAndLoadAddress();
            }
        }
    }
}