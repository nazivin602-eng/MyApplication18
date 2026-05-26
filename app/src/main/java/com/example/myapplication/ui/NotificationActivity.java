package com.example.myapplication.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import com.example.myapplication.models.Notification;
import com.example.myapplication.ui.adapters.NotificationAdapter;
import java.util.ArrayList;
import java.util.List;

public class NotificationActivity extends AppCompatActivity {

    private ListView notificationsListView;
    private NotificationAdapter adapter;
    private List<Notification> notifications;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        initViews();
        loadNotifications();
        setupListeners();
    }

    private void initViews() {
        notificationsListView = findViewById(R.id.notifications_list_view);
    }

    private void loadNotifications() {
        notifications = new ArrayList<>();

        notifications.add(new Notification(1, "Заказ доставлен", "Ваш заказ №ORD-001 доставлен",
                System.currentTimeMillis() - 60 * 60 * 1000, false));
        notifications.add(new Notification(2, "Скидка 20%", "Специальное предложение для вас",
                System.currentTimeMillis() - 24 * 60 * 60 * 1000, false));
        notifications.add(new Notification(3, "Новинки", "Появились новые модели кроссовок",
                System.currentTimeMillis() - 2 * 24 * 60 * 60 * 1000, true));

        adapter = new NotificationAdapter(this, notifications);
        notificationsListView.setAdapter(adapter);
    }

    private void setupListeners() {
        notificationsListView.setOnItemClickListener((parent, view, position, id) -> {
            Notification notification = notifications.get(position);
            notification.setRead(true);
            adapter.notifyDataSetChanged();

            Toast.makeText(this, notification.getTitle(), Toast.LENGTH_SHORT).show();
        });
    }
}