package com.example.name;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    FloatingActionButton fab;
    RecyclerView recyclerView;
    RecyclerAdapter adapter;
    ArrayList<Model> obj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize the ArrayList
        obj = new ArrayList<>();

        // Elements
        fab = findViewById(R.id.fab);
        recyclerView = findViewById(R.id.container);

        // Initialize the adapter with the context and the data
        adapter = new RecyclerAdapter(this, obj);

        // Initialize RecyclerView
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Add some data to the list
        obj.add(new Model("Call Management"));
        obj.add(new Model("Emergency numbers"));
        obj.add(new Model("Tell us your problems"));

        // Optionally set a click listener for the FloatingActionButton
        fab.setOnClickListener(v -> {
            Snackbar.make(v,"Report unavailable",2000).show();
        });
    }
}
