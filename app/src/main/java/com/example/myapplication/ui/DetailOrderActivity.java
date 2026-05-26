package com.example.myapplication.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.models.Order;
import com.example.myapplication.models.Product;
import com.example.myapplication.ui.adapters.ProductCardAdapter;
import java.util.List;

public class DetailOrderActivity extends AppCompatActivity {

    private TextView orderNumber;
    private TextView orderDate;
    private TextView orderStatus;
    private TextView orderTotal;
    private RecyclerView productsRecyclerView;
    private ProductCardAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_order);

        Order order = (Order) getIntent().getSerializableExtra("order");

        initViews();
        displayOrderDetails(order);
    }

    private void initViews() {
        orderNumber = findViewById(R.id.order_number);
        orderDate = findViewById(R.id.order_date);
        orderStatus = findViewById(R.id.order_status);
        orderTotal = findViewById(R.id.order_total);
        productsRecyclerView = findViewById(R.id.products_recycler_view);

        productsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void displayOrderDetails(Order order) {
        orderNumber.setText("Заказ №" + order.getOrderNumber());

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("d MMMM yyyy, HH:mm", new java.util.Locale("ru"));
        orderDate.setText(sdf.format(order.getOrderDate()));

        String statusText = "";
        switch (order.getStatus()) {
            case "delivered":
                statusText = "Доставлен";
                break;
            case "cancelled":
                statusText = "Отменен";
                break;
            case "processing":
                statusText = "В обработке";
                break;
        }
        orderStatus.setText(statusText);

        orderTotal.setText(String.format("Итого: ₽%.2f", order.getTotalPrice()));

        adapter = new ProductCardAdapter(order.getProducts(), new ProductCardAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                startActivity(ProductDetailsActivity.newIntent(DetailOrderActivity.this, product));
            }

            @Override
            public void onFavoriteClick(Product product, int position) {
            }

            @Override
            public void onAddToCartClick(Product product) {
            }
        });
        productsRecyclerView.setAdapter(adapter);
    }
}