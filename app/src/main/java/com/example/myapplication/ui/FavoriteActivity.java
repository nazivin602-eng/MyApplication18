package com.example.myapplication.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.data.FavoriteManager;
import com.example.myapplication.models.Product;
import com.example.myapplication.ui.adapters.ProductCardAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;

public class FavoriteActivity extends AppCompatActivity {

    private RecyclerView favoritesRecyclerView;
    private ProductCardAdapter adapter;
    private BottomNavigationView bottomNavigationView;

    public static Intent newIntent(AppCompatActivity activity) {
        return new Intent(activity, FavoriteActivity.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        initViews();
        setupBottomNavigation();
        loadFavorites();
    }

    private void initViews() {
        favoritesRecyclerView = findViewById(R.id.favorites_recycler_view);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        favoritesRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
    }

    private void setupBottomNavigation() {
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
                startActivity(CartActivity.newIntent(this));
                return true;
            }
            return false;
        });
    }

    private void loadFavorites() {
        List<Product> favorites = FavoriteManager.getInstance().getFavoriteItems();
        adapter = new ProductCardAdapter(favorites, new ProductCardAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                startActivity(ProductDetailsActivity.newIntent(FavoriteActivity.this, product));
            }

            @Override
            public void onFavoriteClick(Product product, int position) {
                FavoriteManager.getInstance().toggleFavorite(product);
                loadFavorites();
            }

            @Override
            public void onAddToCartClick(Product product) {
                // TODO: Add to cart
            }
        });
        favoritesRecyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites();
    }
}