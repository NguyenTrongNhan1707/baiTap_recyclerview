package com.example.baitaprecyclerview.View;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitaprecyclerview.Adapter.LaptopAdapter;
import com.example.baitaprecyclerview.Model.Laptop;
import com.example.baitaprecyclerview.R;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private LaptopAdapter laptopAdapter;
    private List<Laptop> laptopList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view_laptops);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        createLaptopList();
        laptopAdapter = new LaptopAdapter(this, laptopList, laptop -> {
            Toast.makeText(MainActivity.this, "Bạn đã ấn chọn : " + laptop.getName(), Toast.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(laptopAdapter);
    }

    private void createLaptopList() {
        laptopList = new ArrayList<>();
        laptopList.add(new Laptop("Laptop Acer Series", R.drawable.laptop_acer));
        laptopList.add(new Laptop("Laptop lenovo legion", R.drawable.laptop_legion));
        laptopList.add(new Laptop("laptop HP", R.drawable.laptop_hp));
        laptopList.add(new Laptop("MacBook Pro", R.drawable.laptop_macbook));
        laptopList.add(new Laptop("laptop Lenovo ThinkPad", R.drawable.laptop_lenovothinkpad));
        laptopList.add(new Laptop("Laptop Asus", R.drawable.laptop_aus));
        laptopList.add(new Laptop("Laptop Acer Nitro", R.drawable.laptop_acernitro));
        laptopList.add(new Laptop("Laptop Asus G16", R.drawable.laptop_asusg16));
        laptopList.add(new Laptop("Laptop Dell XPS 15", R.drawable.laptop_dell1));
    }
}
