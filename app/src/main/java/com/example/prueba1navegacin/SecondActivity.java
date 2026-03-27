package com.example.prueba1navegacin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {
    private TextView txtTitJv;
    private Button btnNiv1Jv, btnNiv2Jv, btnNiv3Jv, btnNiv4Jv, btnNiv5Jv, btnMen2Jv;
    String categoria = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        btnMen2Jv = findViewById(R.id.btnMen2XML);
        txtTitJv = findViewById(R.id.txtTitXML);
        btnNiv1Jv = findViewById(R.id.btnNiv1XML);
        btnNiv2Jv = findViewById(R.id.btnNiv2XML);
        btnNiv3Jv = findViewById(R.id.btnNiv3XML);
        btnNiv4Jv = findViewById(R.id.btnNiv4XML);
        btnNiv5Jv = findViewById(R.id.btnNiv5XML);
        btnNiv1Jv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent men3 = new Intent(SecondActivity.this, ThirdActivity.class);
                men3.putExtra("ExtraMensaje", "Emociones");
                startActivity(men3);
            }
        });
        Intent men1 = getIntent();
        categoria = men1.getStringExtra("ExtraMensaje");
        txtTitJv.setText("Categoría: " + categoria);//men1.getStringExtra("ExtraMensaje")
        Toast.makeText(SecondActivity.this, "" + categoria, Toast.LENGTH_SHORT).show();

        btnMen2Jv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent men1 = new Intent(SecondActivity.this, MainActivity.class);
                //men1.putExtra("ExtraMensaje", "Cambio de menú hecho");
                startActivity(men1);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}