package com.example.myapplication.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.data.ProductRepository;
import com.example.myapplication.models.Product;
import com.example.myapplication.ui.adapters.ProductCardAdapter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SearchActivity extends AppCompatActivity {

    private EditText searchInput;
    private RecyclerView searchResultsRecyclerView;
    private ListView historyListView;
    private ProductCardAdapter adapter;
    private Set<String> searchHistory;
    private List<String> historyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        searchHistory = new HashSet<>();
        historyList = new ArrayList<>();

        initViews();
        setupSearch();
        loadSearchHistory();
    }

    private void initViews() {
        searchInput = findViewById(R.id.search_input);
        searchResultsRecyclerView = findViewById(R.id.search_results_recycler_view);
        historyListView = findViewById(R.id.history_list_view);

        searchResultsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupSearch() {
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                performSearch(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void performSearch(String query) {
        if (query.isEmpty()) {
            showHistory();
            return;
        }

        String lowerQuery = query.toLowerCase();
        List<Product> allProducts = ProductRepository.getInstance().getAllProducts();
        List<Product> results = new ArrayList<>();

        for (Product product : allProducts) {
            if (product.getName().toLowerCase().contains(lowerQuery) ||
                    product.getDescription().toLowerCase().contains(lowerQuery)) {
                results.add(product);
            }
        }

        if (!results.isEmpty() && !searchHistory.contains(lowerQuery)) {
            searchHistory.add(lowerQuery);
            historyList.add(0, lowerQuery);
            saveSearchHistory();
        }

        showResults(results);
    }

    private void showResults(List<Product> products) {
        historyListView.setVisibility(android.view.View.GONE);
        searchResultsRecyclerView.setVisibility(android.view.View.VISIBLE);

        adapter = new ProductCardAdapter(products, new ProductCardAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                startActivity(ProductDetailsActivity.newIntent(SearchActivity.this, product));
            }

            @Override
            public void onFavoriteClick(Product product, int position) {
            }

            @Override
            public void onAddToCartClick(Product product) {
            }
        });
        searchResultsRecyclerView.setAdapter(adapter);
    }

    private void showHistory() {
        historyListView.setVisibility(android.view.View.VISIBLE);
        searchResultsRecyclerView.setVisibility(android.view.View.GONE);


    }

    private void loadSearchHistory() {
    }

    private void saveSearchHistory() {
    }
}