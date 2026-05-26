package com.example.myapplication.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import com.example.myapplication.data.OrderManager;
import com.example.myapplication.models.Order;
import com.example.myapplication.ui.adapters.OrdersExpandableAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrdersActivity extends AppCompatActivity {

    private ExpandableListView expandableListView;
    private OrdersExpandableAdapter adapter;
    private OrderManager orderManager;
    private List<String> groupTitles;
    private Map<String, List<Order>> ordersMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        orderManager = OrderManager.getInstance();

        initViews();
        loadOrders();
        setupSwipeToRepeatAndCancel();
    }

    private void initViews() {
        expandableListView = findViewById(R.id.orders_expandable_list);
    }

    private void loadOrders() {
        groupTitles = new ArrayList<>();
        ordersMap = new HashMap<>();

        List<Order> todayOrders = orderManager.getTodayOrders();
        if (!todayOrders.isEmpty()) {
            groupTitles.add("Недавние");
            ordersMap.put("Недавние", todayOrders);
        }

        List<Order> yesterdayOrders = orderManager.getYesterdayOrders();
        if (!yesterdayOrders.isEmpty()) {
            groupTitles.add("Вчера");
            ordersMap.put("Вчера", yesterdayOrders);
        }

        List<Order> olderOrders = orderManager.getOlderOrders();
        if (!olderOrders.isEmpty()) {
            for (Order order : olderOrders) {
                String dateKey = formatDate(order.getOrderDate());
                if (!groupTitles.contains(dateKey)) {
                    groupTitles.add(dateKey);
                    ordersMap.put(dateKey, new ArrayList<>());
                }
                ordersMap.get(dateKey).add(order);
            }
        }

        adapter = new OrdersExpandableAdapter(this, groupTitles, ordersMap);
        expandableListView.setAdapter(adapter);

        for (int i = 0; i < groupTitles.size(); i++) {
            expandableListView.expandGroup(i);
        }
    }

    private String formatDate(java.util.Date date) {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("d MMMM yyyy", new java.util.Locale("ru"));
        return sdf.format(date);
    }

    private void setupSwipeToRepeatAndCancel() {

    }

    public void onRepeatOrder(Order order) {
        orderManager.repeatOrder(order);
        Toast.makeText(this, "Заказ добавлен в корзину", Toast.LENGTH_SHORT).show();
    }

    public void onCancelOrder(Order order) {
        orderManager.cancelOrder(order);
        Toast.makeText(this, "Заказ отменен", Toast.LENGTH_SHORT).show();
        loadOrders();
    }
}