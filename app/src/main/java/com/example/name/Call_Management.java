package com.example.name;

import android.Manifest;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Call_Management extends AppCompatActivity {

    CardView b,t,a,c;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_call_management);
        b = findViewById(R.id.bullying);
        t = findViewById(R.id.threats);
        a = findViewById(R.id.abuse);
        c = findViewById(R.id.cyber);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String call= "1098";
                startActivity(new Intent(Intent.ACTION_CALL, Uri.parse("tel: "+call)));
            }
        });

        t.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String call= "100";
                startActivity(new Intent(Intent.ACTION_CALL, Uri.parse("tel: "+call)));
            }
        });
        a.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String call= "100";
                startActivity(new Intent(Intent.ACTION_CALL, Uri.parse("tel: "+call)));
            }
        });
        c.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String call= "1930";
                startActivity(new Intent(Intent.ACTION_CALL, Uri.parse("tel: "+call)));
            }
        });



    }
}