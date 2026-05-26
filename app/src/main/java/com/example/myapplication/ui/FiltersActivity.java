package com.example.myapplication.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import com.example.myapplication.data.ProductRepository;
import com.example.myapplication.models.Product;
import java.util.List;

public class FiltersActivity extends AppCompatActivity {

    private Switch discountSwitch;
    private EditText priceFromInput;
    private EditText priceToInput;
    private CheckBox colorWhiteCheckBox;
    private CheckBox colorBlackCheckBox;
    private CheckBox colorBrownCheckBox;
    private CheckBox typeCasualCheckBox;
    private CheckBox typeSportCheckBox;
    private Button applyButton;
    private Button resetButton;

    public static Intent newIntent(AppCompatActivity activity) {
        return new Intent(activity, FiltersActivity.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filters);

        initViews();
        setupListeners();
    }

    private void initViews() {
        discountSwitch = findViewById(R.id.discount_switch);
        priceFromInput = findViewById(R.id.price_from_input);
        priceToInput = findViewById(R.id.price_to_input);
        colorWhiteCheckBox = findViewById(R.id.color_white_checkbox);
        colorBlackCheckBox = findViewById(R.id.color_black_checkbox);
        colorBrownCheckBox = findViewById(R.id.color_brown_checkbox);
        typeCasualCheckBox = findViewById(R.id.type_casual_checkbox);
        typeSportCheckBox = findViewById(R.id.type_sport_checkbox);
        applyButton = findViewById(R.id.apply_button);
        resetButton = findViewById(R.id.reset_button);
    }

    private void setupListeners() {
        applyButton.setOnClickListener(v -> applyFilters());
        resetButton.setOnClickListener(v -> resetFilters());
    }

    private void applyFilters() {
        String priceFromStr = priceFromInput.getText().toString();
        String priceToStr = priceToInput.getText().toString();

        double minPrice = 0;
        double maxPrice = Double.MAX_VALUE;

        if (!priceFromStr.isEmpty()) {
            try {
                minPrice = Double.parseDouble(priceFromStr);
                if (minPrice < 0) {
                    showError("Цена 'от' не может быть отрицательной");
                    return;
                }
            } catch (NumberFormatException e) {
                showError("Введите корректное число в поле 'Цена от'");
                return;
            }
        }

        if (!priceToStr.isEmpty()) {
            try {
                maxPrice = Double.parseDouble(priceToStr);
                if (maxPrice < 0) {
                    showError("Цена 'до' не может быть отрицательной");
                    return;
                }
                if (minPrice > maxPrice) {
                    showError("Цена 'от' не может быть больше цены 'до'");
                    return;
                }
            } catch (NumberFormatException e) {
                showError("Введите корректное число в поле 'Цена до'");
                return;
            }
        }

        String selectedColor = null;
        if (colorWhiteCheckBox.isChecked()) {
            selectedColor = "Белый";
        } else if (colorBlackCheckBox.isChecked()) {
            selectedColor = "Черный";
        } else if (colorBrownCheckBox.isChecked()) {
            selectedColor = "Коричневый";
        }

        String selectedType = null;
        if (typeCasualCheckBox.isChecked()) {
            selectedType = "повседневная";
        } else if (typeSportCheckBox.isChecked()) {
            selectedType = "спортивная";
        }

        boolean onlyOnSale = discountSwitch.isChecked();

        List<Product> filteredProducts = ProductRepository.getInstance()
                .filterProducts(selectedColor, selectedType, onlyOnSale, minPrice, maxPrice);

        Intent resultIntent = new Intent();
        resultIntent.putExtra("filtered_products", true);
        setResult(RESULT_OK, resultIntent);

        Toast.makeText(this, "Найдено товаров: " + filteredProducts.size(), Toast.LENGTH_SHORT).show();
        finish();
    }

    private void resetFilters() {
        discountSwitch.setChecked(false);
        priceFromInput.setText("");
        priceToInput.setText("");
        colorWhiteCheckBox.setChecked(false);
        colorBlackCheckBox.setChecked(false);
        colorBrownCheckBox.setChecked(false);
        typeCasualCheckBox.setChecked(false);
        typeSportCheckBox.setChecked(false);
    }

    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}