package com.example.myapplication.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.io.IOException;

public class ProfileActivity extends AppCompatActivity {

    private ImageView profileImage;
    private TextView userName;
    private TextView userEmail;
    private Button editProfileButton;
    private Button loyaltyCardButton;
    private LinearLayout profileInfoLayout;
    private EditText editNameInput;
    private EditText editEmailInput;
    private Button saveButton;
    private boolean isEditing = false;

    private ActivityResultLauncher<Intent> cameraLauncher;
    private ActivityResultLauncher<Intent> galleryLauncher;
    private static final int KANDINSKY_REQUEST = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        initViews();
        setupImagePickers();
        setupListeners();
        loadUserData();
    }

    private void initViews() {
        profileImage = findViewById(R.id.profile_image);
        userName = findViewById(R.id.user_name);
        userEmail = findViewById(R.id.user_email);
        editProfileButton = findViewById(R.id.edit_profile_button);
        loyaltyCardButton = findViewById(R.id.loyalty_card_button);
        profileInfoLayout = findViewById(R.id.profile_info_layout);
        editNameInput = findViewById(R.id.edit_name_input);
        editEmailInput = findViewById(R.id.edit_email_input);
        saveButton = findViewById(R.id.save_button);
    }

    private void setupImagePickers() {
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bundle extras = result.getData().getExtras();
                        Bitmap imageBitmap = (Bitmap) extras.get("data");
                        profileImage.setImageBitmap(imageBitmap);
                    }
                }
        );

        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri selectedImage = result.getData().getData();
                        try {
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), selectedImage);
                            profileImage.setImageBitmap(bitmap);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
        );
    }

    private void setupListeners() {
        profileImage.setOnClickListener(v -> showImageSourceDialog());

        editProfileButton.setOnClickListener(v -> {
            if (isEditing) {
                saveProfile();
            } else {
                enableEditing();
            }
        });

        loyaltyCardButton.setOnClickListener(v -> showLoyaltyCard());

        saveButton.setOnClickListener(v -> saveProfile());
    }

    private void showImageSourceDialog() {
        String[] options = {"Камера", "Галерея", "Кандинский"};

        new AlertDialog.Builder(this)
                .setTitle("Выберите источник")
                .setItems(options, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            openCamera();
                            break;
                        case 1:
                            openGallery();
                            break;
                        case 2:
                            openKandinsky();
                            break;
                    }
                })
                .show();
    }

    private void openCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraLauncher.launch(takePictureIntent);
    }

    private void openGallery() {
        Intent pickPhotoIntent = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        galleryLauncher.launch(pickPhotoIntent);
    }

    private void openKandinsky() {
        Toast.makeText(this, "Открытие Kandinsky AI...", Toast.LENGTH_SHORT).show();
        // TODO: Интеграция с Kandinsky API
    }

    private void loadUserData() {
        userName.setText("Иван Иванов");
        userEmail.setText("ivan@example.com");
        profileImage.setImageResource(R.drawable.default_avatar);
    }

    private void enableEditing() {
        isEditing = true;
        profileInfoLayout.setVisibility(View.GONE);
        editNameInput.setText(userName.getText().toString());
        editEmailInput.setText(userEmail.getText().toString());
        editNameInput.setVisibility(View.VISIBLE);
        editEmailInput.setVisibility(View.VISIBLE);
        saveButton.setVisibility(View.VISIBLE);
        editProfileButton.setText("Отмена");
    }

    private void saveProfile() {
        String newName = editNameInput.getText().toString();
        String newEmail = editEmailInput.getText().toString();

        if (newName.isEmpty() || newEmail.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }

        userName.setText(newName);
        userEmail.setText(newEmail);

        isEditing = false;
        profileInfoLayout.setVisibility(View.VISIBLE);
        editNameInput.setVisibility(View.GONE);
        editEmailInput.setVisibility(View.GONE);
        saveButton.setVisibility(View.GONE);
        editProfileButton.setText("Редактировать профиль");

        Toast.makeText(this, "Профиль обновлен", Toast.LENGTH_SHORT).show();
    }

    private void showLoyaltyCard() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View sheetView = getLayoutInflater().inflate(R.layout.dialog_loyalty_card, null);

        ImageView qrCodeImage = sheetView.findViewById(R.id.qr_code_image);
        Button closeButton = sheetView.findViewById(R.id.close_button);

        generateQRCode("user123456", qrCodeImage);

        closeButton.setOnClickListener(v -> {
            WindowManager.LayoutParams layoutParams = getWindow().getAttributes();
            layoutParams.screenBrightness = WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_NONE;
            getWindow().setAttributes(layoutParams);
            bottomSheetDialog.dismiss();
        });

        bottomSheetDialog.setOnShowListener(dialog -> {
            WindowManager.LayoutParams layoutParams = getWindow().getAttributes();
            layoutParams.screenBrightness = 0.75f;
            getWindow().setAttributes(layoutParams);
        });

        bottomSheetDialog.setContentView(sheetView);
        bottomSheetDialog.show();
    }

    private void generateQRCode(String data, ImageView qrImage) {
        QRCodeWriter writer = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = writer.encode(data, BarcodeFormat.QR_CODE, 512, 512);
            int width = bitMatrix.getWidth();
            int height = bitMatrix.getHeight();
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    bitmap.setPixel(x, y, bitMatrix.get(x, y) ? android.graphics.Color.BLACK : android.graphics.Color.WHITE);
                }
            }
            qrImage.setImageBitmap(bitmap);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }
}
