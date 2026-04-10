package com.example.sqlitelab;


import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class SqliteActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private EditText idEditText,nameEditText, emailEditText;

    private TextView dataTextView;
    private Button insertButton, readButton, updateButton, deleteButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sqlite);

        dbHelper = new DatabaseHelper(this);
        idEditText = findViewById(R.id.idEditText);
        nameEditText = findViewById(R.id.nameEditText);
        emailEditText = findViewById(R.id.emailEditText);
        dataTextView = findViewById(R.id.dataTextView);

        insertButton = findViewById(R.id.insertButton);
        readButton = findViewById(R.id.readButton);
        updateButton = findViewById(R.id.updateButton);
        deleteButton = findViewById(R.id.deleteButton);

        // INSERT
        insertButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString();
            String email = emailEditText.getText().toString();
            dbHelper.insertData(name, email);
        });

        // READ
        readButton.setOnClickListener(v -> {
            Cursor cursor = dbHelper.getData();
            StringBuilder data = new StringBuilder();

            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndex("id"));
                    String name = cursor.getString(cursor.getColumnIndex("name"));
                    String email = cursor.getString(cursor.getColumnIndex("email"));

                    data.append("ID: ").append(id)
                            .append(", Name: ").append(name)
                            .append(", Email: ").append(email)
                            .append("\n");

                } while (cursor.moveToNext());
            }

            cursor.close();
            dataTextView.setText(data.toString());
        });

        // UPDATE (ID = 1)
        updateButton.setOnClickListener(v -> {
            int id = Integer.parseInt(idEditText.getText().toString());
            String name = nameEditText.getText().toString();
            String email = emailEditText.getText().toString();
            dbHelper.updateData(id, name, email);
        });

        // DELETE (ID = 1)
        deleteButton.setOnClickListener(v -> {
            int id = Integer.parseInt(idEditText.getText().toString());
            dbHelper.deleteData(id);
        });
    }
}