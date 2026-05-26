package com.example.myapplication.ui.adapters;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.data.FavoriteManager;
import com.example.myapplication.models.Product;
import java.util.List;

public class ProductCardAdapter extends RecyclerView.Adapter<ProductCardAdapter.ViewHolder> {

    private List<Product> products;
    private OnProductClickListener listener;

    public interface OnProductClickListener {
        void onProductClick(Product product);
        void onFavoriteClick(Product product, int position);
        void onAddToCartClick(Product product);
    }

    public ProductCardAdapter(List<Product> products, OnProductClickListener listener) {
        this.products = products;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = products.get(position);
        holder.bind(product, position);
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName;
        TextView productPrice;
        TextView productDiscountPrice;
        ImageView favoriteIcon;
        ImageView addToCartIcon;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.product_image);
            productName = itemView.findViewById(R.id.product_name);
            productPrice = itemView.findViewById(R.id.product_price);
            productDiscountPrice = itemView.findViewById(R.id.product_discount_price);
            favoriteIcon = itemView.findViewById(R.id.favorite_icon);
            addToCartIcon = itemView.findViewById(R.id.add_to_cart_icon);
        }

        void bind(Product product, int position) {
            productImage.setImageResource(product.getImageResId());
            productName.setText(product.getName());

            if (product.getDiscountPrice() > 0) {
                productPrice.setText(String.format("₽%.0f", product.getPrice()));
                productPrice.setPaintFlags(productPrice.getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
                productDiscountPrice.setVisibility(View.VISIBLE);
                productDiscountPrice.setText(String.format("₽%.0f", product.getDiscountPrice()));
            } else {
                productPrice.setText(String.format("₽%.0f", product.getPrice()));
                productDiscountPrice.setVisibility(View.GONE);
            }

            favoriteIcon.setImageResource(product.isFavorite() ?
                    R.drawable.ic_favorite_filled : R.drawable.ic_favorite_empty);

            favoriteIcon.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onFavoriteClick(product, position);
                }
            });

            addToCartIcon.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onAddToCartClick(product);
                }
            });

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onProductClick(product);
                }
            });
        }
    }

    public void updateProducts(List<Product> newProducts) {
        this.products = newProducts;
        notifyDataSetChanged();
    }
}