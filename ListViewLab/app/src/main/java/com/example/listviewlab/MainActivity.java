package com.example.listviewlab;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Step 5.1: Connect ListView
        listView = findViewById(R.id.listViewColors);

        // Step 5.2: Create String Array
        String[] colors = {"Red", "Blue", "Green", "Yellow", "Black"};

        // Step 5.3: Create Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                colors
        );

        // Step 5.4: Set Adapter to ListView
        listView.setAdapter(adapter);
    }
}