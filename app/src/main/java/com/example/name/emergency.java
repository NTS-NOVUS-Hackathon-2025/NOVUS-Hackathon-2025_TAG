package com.example.name;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class emergency extends AppCompatActivity {
    CardView nd,f,p,h;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_emergency);

        nd = findViewById(R.id.nd);
        f = findViewById(R.id.fire);
        p = findViewById(R.id.police);
        h = findViewById(R.id.ambu);

        nd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String call= "112";
                startActivity(new Intent(Intent.ACTION_CALL, Uri.parse("tel: "+call)));
            }
        });

        f.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String call= "101";
                startActivity(new Intent(Intent.ACTION_CALL, Uri.parse("tel: "+call)));
            }
        });
        p.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String call= "100";
                startActivity(new Intent(Intent.ACTION_CALL, Uri.parse("tel: "+call)));
            }
        });
        h.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String call= "102";
                startActivity(new Intent(Intent.ACTION_CALL, Uri.parse("tel: "+call)));
            }
        });
    }
}