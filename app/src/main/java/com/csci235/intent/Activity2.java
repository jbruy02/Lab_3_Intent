package com.csci235.intent;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class Activity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

        String userInput = getIntent().getStringExtra("USER_INPUT");
        TextView textView = findViewById(R.id.textView);
        textView.setText(userInput);
    }
}
