package com.example.myapplication.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.data.ProductRepository;
import com.example.myapplication.models.Product;
import com.example.myapplication.ui.adapters.ProductCardAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;

public class CatalogActivity extends AppCompatActivity {

    private RecyclerView productsRecyclerView;
    private ProductCardAdapter adapter;
    private Button filterButton;
    private BottomNavigationView bottomNavigationView;
    private List<Product> allProducts;

    public static Intent newIntent(AppCompatActivity activity) {
        return new Intent(activity, CatalogActivity.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalog);

        initViews();
        setupBottomNavigation();
        loadProducts();

        filterButton.setOnClickListener(v -> {
            startActivity(FiltersActivity.newIntent(this));
        });
    }

    private void initViews() {
        productsRecyclerView = findViewById(R.id.products_recycler_view);
        filterButton = findViewById(R.id.filter_button);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        productsRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setSelectedItemId(R.id.nav_catalog);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                startActivity(HomeActivity.newIntent(this));
                finish();
                return true;
            } else if (itemId == R.id.nav_catalog) {
                return true;
            } else if (itemId == R.id.nav_cart) {
                startActivity(CartActivity.newIntent(this));
                return true;
            } else if (itemId == R.id.nav_profile) {
                // TODO: Profile Activity
                return true;
            }
            return false;
        });
    }

    private void loadProducts() {
        allProducts = ProductRepository.getInstance().getAllProducts();
        adapter = new ProductCardAdapter(allProducts, new ProductCardAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                startActivity(ProductDetailsActivity.newIntent(CatalogActivity.this, product));
            }

            @Override
            public void onFavoriteClick(Product product, int position) {
                // TODO: Toggle favorite
                Toast.makeText(CatalogActivity.this, "Добавлено в избранное", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAddToCartClick(Product product) {
                // TODO: Add to cart
                Toast.makeText(CatalogActivity.this, "Добавлено в корзину", Toast.LENGTH_SHORT).show();
            }
        });
        productsRecyclerView.setAdapter(adapter);
    }

    public void updateProducts(List<Product> filteredProducts) {
        adapter.updateProducts(filteredProducts);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
    }
}