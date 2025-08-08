package com.example.name;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.google.android.material.snackbar.Snackbar;

public class Chat extends AppCompatActivity {
    Spinner s1, s2, s3, s4, s5, s6, s7;
    EditText s8;
    AppCompatButton btn;
    String q1,q2,q3,q4,q5,q6,q7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chat);

        s1 = findViewById(R.id.q1);
        s2 = findViewById(R.id.q2);
        s3 = findViewById(R.id.q3);
        s4 = findViewById(R.id.q4);
        s5 = findViewById(R.id.q5);
        s6 = findViewById(R.id.q6);
        s7 = findViewById(R.id.q7);
        s8 = findViewById(R.id.q8);
        btn = findViewById(R.id.submit);

        // ArrayAdapter setup
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.bullied_how_often, android.R.layout.simple_spinner_dropdown_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Setting the adapter to all spinners
        s1.setAdapter(adapter);
        s2.setAdapter(adapter);
        s3.setAdapter(adapter);
        s4.setAdapter(adapter);
        s5.setAdapter(adapter);
        s6.setAdapter(adapter);
        s7.setAdapter(adapter);

        // Using setOnItemSelectedListener for Spinners
        s1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String q1 = parent.getItemAtPosition(position).toString().toLowerCase().trim();

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Handle if nothing is selected
            }
        });

        s2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String q2 = parent.getItemAtPosition(position).toString().toLowerCase().trim();
                // Handle the selected item here
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }


        });

        s3.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String q3 = parent.getItemAtPosition(position).toString().toLowerCase().trim();
                // Handle the selected item here
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Handle if nothing is selected
            }
        });

        s4.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String q4 = parent.getItemAtPosition(position).toString().toLowerCase().trim();
                // Handle the selected item here
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Handle if nothing is selected
            }
        });

        s5.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String q5 = parent.getItemAtPosition(position).toString().toLowerCase().trim();
                // Handle the selected item here
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Handle if nothing is selected
            }
        });

        s6.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String q6 = parent.getItemAtPosition(position).toString().toLowerCase().trim();
                // Handle the selected item here
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Handle if nothing is selected
            }
        });

        s7.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String q7 = parent.getItemAtPosition(position).toString().toLowerCase().trim();
                // Handle the selected item here
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Handle if nothing is selected
            }
        });
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String no_of_issue= s8.getText().toString().toLowerCase();

                Snackbar.make(v,"Be calm, We are there to help you, feel relaxed while we send this to your school",3000).show();
            }
        });
    }


}
