package com.example.prueba1navegacin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btnMen1Jv, btnOpc2Jv, btnOpc3Jv, btnOpc4Jv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnMen1Jv = findViewById(R.id.btnMen1XML);
        btnOpc2Jv = findViewById(R.id.btnOpc2XML);
        btnOpc3Jv = findViewById(R.id.btnOpc3XML);
        btnOpc4Jv = findViewById(R.id.btnOpc4XML);
        btnMen1Jv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent men2 = new Intent(MainActivity.this, SecondActivity.class);
                men2.putExtra("ExtraMensaje", "Emociones");
                startActivity(men2);
            }
        });
        btnOpc2Jv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent men2 = new Intent(MainActivity.this, SecondActivity.class);
                men2.putExtra("ExtraMensaje", "Acentos");
                startActivity(men2);
            }
        });
        btnOpc3Jv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent men2 = new Intent(MainActivity.this, SecondActivity.class);
                men2.putExtra("ExtraMensaje", "Animales");
                startActivity(men2);
            }
        });
        btnOpc4Jv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent men2 = new Intent(MainActivity.this, SecondActivity.class);
                men2.putExtra("ExtraMensaje", "Objetos");
                startActivity(men2);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}