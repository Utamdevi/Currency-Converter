package com.task10.bmicalculator;

import static com.task10.bmicalculator.R.*;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
Button btnC;
TextView result;
EditText txtW, txtH;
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
        btnC = findViewById(R.id.btnC);
        txtH = findViewById(R.id.txtHeight);
        txtW = findViewById(R.id.txtWeight);
        result = findViewById(R.id.txtResult);

        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double weight= Double.parseDouble(txtW.getText().toString());
                Double height= Double.parseDouble(txtH.getText().toString());

                Double bmi = weight / (height*height);
                result.setText("BMI Score is " +bmi);
            }
        });
    }
}