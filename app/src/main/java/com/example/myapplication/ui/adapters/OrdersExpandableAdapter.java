package com.example.myapplication.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.example.myapplication.R;
import com.example.myapplication.models.Order;
import com.example.myapplication.ui.OrdersActivity;
import java.util.List;
import java.util.Map;

public class OrdersExpandableAdapter extends BaseExpandableListAdapter {

    private Context context;
    private List<String> groupTitles;
    private Map<String, List<Order>> ordersMap;
    private LayoutInflater inflater;

    public OrdersExpandableAdapter(Context context, List<String> groupTitles, Map<String, List<Order>> ordersMap) {
        this.context = context;
        this.groupTitles = groupTitles;
        this.ordersMap = ordersMap;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getGroupCount() {
        return groupTitles.size();
    }

    @Override
    public int getChildrenCount(int groupPosition) {
        String title = groupTitles.get(groupPosition);
        return ordersMap.get(title).size();
    }

    @Override
    public Object getGroup(int groupPosition) {
        return groupTitles.get(groupPosition);
    }

    @Override
    public Object getChild(int groupPosition, int childPosition) {
        String title = groupTitles.get(groupPosition);
        return ordersMap.get(title).get(childPosition);
    }

    @Override
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override
    public long getChildId(int groupPosition, int childPosition) {
        return childPosition;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_order_group, parent, false);
        }

        TextView groupTitle = convertView.findViewById(R.id.group_title);
        groupTitle.setText(groupTitles.get(groupPosition));

        return convertView;
    }

    @Override
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_order_card, parent, false);
        }

        Order order = (Order) getChild(groupPosition, childPosition);

        TextView orderNumber = convertView.findViewById(R.id.order_number);
        TextView orderDate = convertView.findViewById(R.id.order_date);
        TextView orderTotal = convertView.findViewById(R.id.order_total);
        TextView orderQuantity = convertView.findViewById(R.id.order_quantity);
        Button repeatButton = convertView.findViewById(R.id.repeat_button);
        Button cancelButton = convertView.findViewById(R.id.cancel_button);

        orderNumber.setText("Заказ №" + order.getOrderNumber());

        if (order.isToday()) {
            long minutes = order.getMinutesSinceOrder();
            if (minutes < 60) {
                orderDate.setText(minutes + " минут назад");
            } else {
                orderDate.setText((minutes / 60) + " часов назад");
            }
        } else {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("HH:mm", new java.util.Locale("ru"));
            orderDate.setText(sdf.format(order.getOrderDate()));
        }

        orderTotal.setText(String.format("₽%.2f", order.getTotalPrice()));
        orderQuantity.setText(order.getQuantity() + " товаров");

        setupSwipe(convertView, order);

        repeatButton.setOnClickListener(v -> {
            if (context instanceof OrdersActivity) {
                ((OrdersActivity) context).onRepeatOrder(order);
            }
        });

        cancelButton.setOnClickListener(v -> {
            if (context instanceof OrdersActivity) {
                ((OrdersActivity) context).onCancelOrder(order);
            }
        });

        return convertView;
    }

    private void setupSwipe(View view, Order order) {
        view.setOnTouchListener(new OnSwipeTouchListener(view.getContext()) {
            @Override
            public void onSwipeRight() {
                if (context instanceof OrdersActivity) {
                    ((OrdersActivity) context).onRepeatOrder(order);
                }
            }

            @Override
            public void onSwipeLeft() {
                if (context instanceof OrdersActivity) {
                    ((OrdersActivity) context).onCancelOrder(order);
                }
            }
        });
    }

    @Override
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }
}