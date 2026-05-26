package com.example.myapplication.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.models.Product;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private List<Product> cartItems;
    private OnCartItemChangeListener listener;

    public interface OnCartItemChangeListener {
        void onQuantityChanged(Product product, int newQuantity);
        void onItemRemoved(Product product);
    }

    public CartAdapter(List<Product> cartItems, OnCartItemChangeListener listener) {
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = cartItems.get(position);
        holder.bind(product, position);
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName;
        TextView productPrice;
        TextView quantityText;
        Button increaseButton;
        Button decreaseButton;
        Button deleteButton;
        View swipeLeftIndicator;
        View swipeRightIndicator;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.product_image);
            productName = itemView.findViewById(R.id.product_name);
            productPrice = itemView.findViewById(R.id.product_price);
            quantityText = itemView.findViewById(R.id.quantity_text);
            increaseButton = itemView.findViewById(R.id.increase_button);
            decreaseButton = itemView.findViewById(R.id.decrease_button);
            deleteButton = itemView.findViewById(R.id.delete_button);
            swipeLeftIndicator = itemView.findViewById(R.id.swipe_left_indicator);
            swipeRightIndicator = itemView.findViewById(R.id.swipe_right_indicator);

            increaseButton.setVisibility(View.GONE);
            decreaseButton.setVisibility(View.GONE);
            deleteButton.setVisibility(View.GONE);
        }

        void bind(Product product, int position) {
            productImage.setImageResource(product.getImageResId());
            productName.setText(product.getName());
            productPrice.setText(String.format("₽%.0f", product.getFinalPrice()));
            quantityText.setText(String.valueOf(product.getQuantity()));

            itemView.setOnTouchListener(new OnSwipeTouchListener(itemView.getContext()) {
                @Override
                public void onSwipeRight() {
                    increaseButton.setVisibility(View.VISIBLE);
                    decreaseButton.setVisibility(View.VISIBLE);
                    deleteButton.setVisibility(View.GONE);

                    itemView.postDelayed(() -> {
                        increaseButton.setVisibility(View.GONE);
                        decreaseButton.setVisibility(View.GONE);
                    }, 3000);
                }

                @Override
                public void onSwipeLeft() {
                    increaseButton.setVisibility(View.GONE);
                    decreaseButton.setVisibility(View.GONE);
                    deleteButton.setVisibility(View.VISIBLE);

                    itemView.postDelayed(() -> {
                        deleteButton.setVisibility(View.GONE);
                    }, 3000);
                }
            });

            increaseButton.setOnClickListener(v -> {
                int newQuantity = product.getQuantity() + 1;
                product.setQuantity(newQuantity);
                quantityText.setText(String.valueOf(newQuantity));
                if (listener != null) {
                    listener.onQuantityChanged(product, newQuantity);
                }
            });

            decreaseButton.setOnClickListener(v -> {
                int newQuantity = product.getQuantity() - 1;
                if (newQuantity >= 1) {
                    product.setQuantity(newQuantity);
                    quantityText.setText(String.valueOf(newQuantity));
                    if (listener != null) {
                        listener.onQuantityChanged(product, newQuantity);
                    }
                }
            });

            deleteButton.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemRemoved(product);
                }
            });
        }
    }
}