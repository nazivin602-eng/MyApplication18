package com.example.myapplication.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.data.CartManager;
import com.example.myapplication.models.Product;
import com.example.myapplication.ui.adapters.CartAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView cartRecyclerView;
    private CartAdapter adapter;
    private TextView totalPriceText;
    private Button checkoutButton;
    private BottomNavigationView bottomNavigationView;

    public static Intent newIntent(AppCompatActivity activity) {
        return new Intent(activity, CartActivity.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        initViews();
        setupBottomNavigation();
        loadCartItems();

        checkoutButton.setOnClickListener(v -> {
            startActivity(CheckoutActivity.newIntent(this));
        });
    }

    private void initViews() {
        cartRecyclerView = findViewById(R.id.cart_recycler_view);
        totalPriceText = findViewById(R.id.total_price_text);
        checkoutButton = findViewById(R.id.checkout_button);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setSelectedItemId(R.id.nav_cart);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                startActivity(HomeActivity.newIntent(this));
                finish();
                return true;
            } else if (itemId == R.id.nav_catalog) {
                startActivity(CatalogActivity.newIntent(this));
                finish();
                return true;
            } else if (itemId == R.id.nav_cart) {
                return true;
            } else if (itemId == R.id.nav_profile) {
                // TODO: Profile Activity
                return true;
            }
            return false;
        });
    }

    private void loadCartItems() {
        List<Product> cartItems = CartManager.getInstance().getCartItems();
        adapter = new CartAdapter(cartItems, new CartAdapter.OnCartItemChangeListener() {
            @Override
            public void onQuantityChanged(Product product, int newQuantity) {
                CartManager.getInstance().updateQuantity(product, newQuantity);
                updateTotalPrice();
            }

            @Override
            public void onItemRemoved(Product product) {
                CartManager.getInstance().removeFromCart(product);
                loadCartItems();
                updateTotalPrice();
            }
        });
        cartRecyclerView.setAdapter(adapter);
        updateTotalPrice();
    }

    private void updateTotalPrice() {
        double total = CartManager.getInstance().getTotalPrice();
        totalPriceText.setText(String.format("Итого: ₽%.2f", total));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCartItems();
    }
}