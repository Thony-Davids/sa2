package com.example.shoppingapp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.time.Instant;
import java.util.ArrayList;
import com.bumptech.glide.Glide;
public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {
    private ArrayList<Product> productList;
    private Context context;

    public ProductAdapter(Context context, ArrayList<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName, productPrice;

        public ViewHolder(View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.productImage);
            productName = itemView.findViewById(R.id.productName);
            productPrice = itemView.findViewById(R.id.productPrice);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.productName.setText(product.getName());
        holder.productPrice.setText("$" + product.getPrice());

        // Use Glide to load the image safely

        Glide.with(context)
                .load(product.getImageUriString())
                .placeholder(android.R.drawable.ic_menu_gallery) // Built-in "gallery" icon
                .error(android.R.drawable.stat_notify_error)    // Built-in "error" icon
                .into(holder.productImage);

        holder.itemView.setOnClickListener(v -> {
            // Create the intent to go to the Detail Screen
            Intent intent = new Intent(context, ProductDetailActivity.class);

            // Pass the data so the next screen knows what to show
            intent.putExtra("name", product.getName());
            intent.putExtra("price", product.getPrice());
            intent.putExtra("image", product.getImageUriString());

            // Start the activity using the adapter's context
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return productList.size(); }
}

