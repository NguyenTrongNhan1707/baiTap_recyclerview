package com.example.baitaprecyclerview.Adapter;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.baitaprecyclerview.Model.Laptop;
import com.example.baitaprecyclerview.R;

import java.util.List;

public class LaptopAdapter extends RecyclerView.Adapter<LaptopAdapter.LaptopViewHolder> {

    // Interface để xử lý sự kiện click
    public interface OnItemClickListener {
        void onItemClick(Laptop laptop);
    }

    private final List<Laptop> laptopList;
    private final OnItemClickListener listener;
    private final Context context;

    public LaptopAdapter(Context context, List<Laptop> laptopList, OnItemClickListener listener) {
        this.context = context;
        this.laptopList = laptopList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LaptopViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_laptop, parent, false);
        return new LaptopViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LaptopViewHolder holder, int position) {
        Laptop currentLaptop = laptopList.get(position);
        holder.bind(currentLaptop, listener);
    }

    @Override
    public int getItemCount() {
        return laptopList.size();
    }
    class LaptopViewHolder extends RecyclerView.ViewHolder {
        ImageView laptopImage;
        TextView laptopName;

        public LaptopViewHolder(@NonNull View itemView) {
            super(itemView);
            laptopImage = itemView.findViewById(R.id.image_laptop);
            laptopName = itemView.findViewById(R.id.text_laptop_name);
        }

        public void bind(final Laptop laptop, final OnItemClickListener listener) {
            laptopName.setText(laptop.getName());
            Glide.with(context)
                    .load(laptop.getImageResourceId())
                    .into(laptopImage);

            itemView.setOnClickListener(v -> listener.onItemClick(laptop));
        }
    }
}