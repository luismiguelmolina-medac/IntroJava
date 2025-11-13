package com.arquitecturaviva.javaintro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText num2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText num1 = findViewById(R.id.etNumero1);
        num2 = findViewById(R.id.etNumero2);
        TextView result = findViewById(R.id.tvResultado);
        Button calcular = findViewById(R.id.bCalcular);

        result.setText("Introduce el primer numero");
        calcular.setText(R.string.sumar);

        calcular.setOnClickListener(view -> {
            double n1 = Double.parseDouble(num1.getText().toString());
            double n2 = Double.parseDouble(num2.getText().toString());

            result.setText("Resultado: " + (n1 + n2));

            Toast.makeText(this, "Esto es un mensaje", Toast.LENGTH_LONG).show();

            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("resultado", n1 + n2);
            startActivity(intent);
        });
    }
}