package com.example.myapplication.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.example.myapplication.R;
import com.example.myapplication.data.CartManager;
import com.example.myapplication.data.FavoriteManager;
import com.example.myapplication.models.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductDetailsActivity extends AppCompatActivity {

    private Product product;
    private ImageView productImage;
    private TextView productName;
    private TextView productPrice;
    private TextView productDescription;
    private TextView readMoreButton;
    private Button addToCartButton;
    private ImageView favoriteButton;
    private ViewPager2 imagePager;
    private boolean isDescriptionExpanded = false;

    public static Intent newIntent(AppCompatActivity activity, Product product) {
        Intent intent = new Intent(activity, ProductDetailsActivity.class);
        intent.putExtra("product", product);
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        product = (Product) getIntent().getSerializableExtra("product");

        initViews();
        setupProductDetails();
        setupDescriptionToggle();
        setupFavoriteButton();
        setupAddToCartButton();
        setupImageSwipe();
    }

    private void initViews() {
        productImage = findViewById(R.id.product_image);
        productName = findViewById(R.id.product_name);
        productPrice = findViewById(R.id.product_price);
        productDescription = findViewById(R.id.product_description);
        readMoreButton = findViewById(R.id.read_more_button);
        addToCartButton = findViewById(R.id.add_to_cart_button);
        favoriteButton = findViewById(R.id.favorite_button);
        imagePager = findViewById(R.id.image_pager);
    }

    private void setupProductDetails() {
        productName.setText(product.getName());

        if (product.getDiscountPrice() > 0) {
            productPrice.setText(String.format("₽%.0f", product.getDiscountPrice()));
        } else {
            productPrice.setText(String.format("₽%.0f", product.getPrice()));
        }

        productImage.setImageResource(product.getImageResId());

        productDescription.setMaxLines(2);
        productDescription.setEllipsize(android.text.TextUtils.TruncateAt.END);
        productDescription.setText(product.getDescription());
    }

    private void setupDescriptionToggle() {
        readMoreButton.setOnClickListener(v -> {
            if (isDescriptionExpanded) {
                productDescription.setMaxLines(2);
                readMoreButton.setText("подробнее");
                isDescriptionExpanded = false;
            } else {
                productDescription.setMaxLines(Integer.MAX_VALUE);
                readMoreButton.setText("свернуть");
                isDescriptionExpanded = true;
            }
        });
    }

    private void setupFavoriteButton() {
        updateFavoriteIcon();
        favoriteButton.setOnClickListener(v -> {
            FavoriteManager.getInstance().toggleFavorite(product);
            updateFavoriteIcon();
        });
    }

    private void updateFavoriteIcon() {
        favoriteButton.setImageResource(product.isFavorite() ?
                R.drawable.ic_favorite_filled : R.drawable.ic_favorite_empty);
    }

    private void setupAddToCartButton() {
        addToCartButton.setOnClickListener(v -> {
            CartManager.getInstance().addToCart(product);
            addToCartButton.setText("В корзине");
            addToCartButton.setEnabled(false);
        });
    }

    private void setupImageSwipe() {
        List<Product> allProducts = com.example.myapplication.data.ProductRepository.getInstance().getAllProducts();
        int currentIndex = allProducts.indexOf(product);

    }
}