package com.example.eventhandling;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btn;
    RelativeLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn = findViewById(R.id.btnClick);
        layout = findViewById(R.id.mainLayout);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // Show message from string resource
                Toast.makeText(MainActivity.this, getString(R.string.click_message), Toast.LENGTH_SHORT).show();

                // Change background color from resource
                layout.setBackgroundColor(getResources().getColor(R.color.bg_color));
            }
        });
    }
}