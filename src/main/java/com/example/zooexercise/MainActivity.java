package com.example.zooexercise;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.home_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(l->{});
        Intent intent = new Intent(this, AddAnimal.class);

        Button btnView = findViewById(R.id.btnView);
        btnView.setOnClickListener(l->{});
        Button btnAbout = findViewById(R.id.btnAbout);
        btnAbout.setOnClickListener(l->{});
    }

    private void openSecondActivity() {

        Intent intent = new Intent(MainActivity.this, AddAnimal.class);

        startActivity(intent);

    }
}