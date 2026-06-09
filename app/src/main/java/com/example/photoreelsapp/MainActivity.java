package com.example.photoreelsapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<PhotoModel> photoList;
    PhotoAdapter photoAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        // Create ArrayList
        photoList = new ArrayList<>();

        // Add Images
        photoList.add(new PhotoModel(R.drawable.img1));
        photoList.add(new PhotoModel(R.drawable.img2));
        photoList.add(new PhotoModel(R.drawable.img3));
        photoList.add(new PhotoModel(R.drawable.img4));
        photoList.add(new PhotoModel(R.drawable.img5));
        photoList.add(new PhotoModel(R.drawable.img6));
        photoList.add(new PhotoModel(R.drawable.img7));
        photoList.add(new PhotoModel(R.drawable.img8));
        photoList.add(new PhotoModel(R.drawable.img9));
        photoList.add(new PhotoModel(R.drawable.img10));

        // Adapter
        photoAdapter = new PhotoAdapter(photoList);

        // Vertical Layout Manager
        LinearLayoutManager linearLayoutManager =
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                );

        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(photoAdapter);

        // Reel-like snapping effect
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        pagerSnapHelper.attachToRecyclerView(recyclerView);
    }
}