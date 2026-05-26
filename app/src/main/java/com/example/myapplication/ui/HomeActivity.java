package com.example.myapplication.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.data.ProductRepository;
import com.example.myapplication.models.Product;
import com.example.myapplication.ui.adapters.ProductCardAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView popularRecyclerView;
    private RecyclerView newRecyclerView;
    private ProductCardAdapter popularAdapter;
    private ProductCardAdapter newAdapter;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        setupBottomNavigation();
        loadProducts();
    }

    private void initViews() {
        popularRecyclerView = findViewById(R.id.popular_recycler_view);
        newRecyclerView = findViewById(R.id.new_recycler_view);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        popularRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        newRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_catalog) {
                startActivity(CatalogActivity.newIntent(this));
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
        List<Product> popularProducts = ProductRepository.getInstance().getPopularProducts();
        popularAdapter = new ProductCardAdapter(popularProducts, new ProductCardAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                startActivity(ProductDetailsActivity.newIntent(HomeActivity.this, product));
            }

            @Override
            public void onFavoriteClick(Product product, int position) {
                // TODO: Toggle favorite
            }

            @Override
            public void onAddToCartClick(Product product) {
                // TODO: Add to cart
            }
        });
        popularRecyclerView.setAdapter(popularAdapter);

        List<Product> allProducts = ProductRepository.getInstance().getAllProducts();
        newAdapter = new ProductCardAdapter(allProducts, new ProductCardAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                startActivity(ProductDetailsActivity.newIntent(HomeActivity.this, product));
            }

            @Override
            public void onFavoriteClick(Product product, int position) {
                // TODO: Toggle favorite
            }

            @Override
            public void onAddToCartClick(Product product) {
                // TODO: Add to cart
            }
        });
        newRecyclerView.setAdapter(newAdapter);
    }
}