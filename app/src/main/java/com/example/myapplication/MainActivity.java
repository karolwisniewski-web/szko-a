package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText editTextNumberDecimal3, editTextNumberDecimal2, editTextNumberDecimal4;
    Button button, button2, button3, button4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            editTextNumberDecimal3 = findViewById(R.id.editTextNumberDecimal3);
            editTextNumberDecimal2 = findViewById(R.id.editTextNumberDecimal2);
            editTextNumberDecimal4 = findViewById(R.id.editTextNumberDecimal4);
            button = findViewById(R.id.button);
            button2 = findViewById(R.id.button2);
            button3 = findViewById(R.id.button3);
            button4 = findViewById(R.id.button4);

            // DODAWANIE
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String num1Str = editTextNumberDecimal3.getText().toString();
                    String num2Str = editTextNumberDecimal2.getText().toString();

                    if (!num1Str.isEmpty() && !num2Str.isEmpty()) {
                        try {
                            double num1 = Double.parseDouble(num1Str);
                            double num2 = Double.parseDouble(num2Str);
                            double suma = num1 + num2;
                            editTextNumberDecimal4.setText("Wynik: " + suma);
                        } catch (NumberFormatException e) {
                            editTextNumberDecimal4.setText("Niepoprawne dane wejściowe!");
                        }
                    } else {
                        editTextNumberDecimal4.setText("Proszę wpisać obie liczby!");
                    }
                }
            });

            // ODEJMOWANIE
            button3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String num1Str = editTextNumberDecimal3.getText().toString();
                    String num2Str = editTextNumberDecimal2.getText().toString();

                    if (!num1Str.isEmpty() && !num2Str.isEmpty()) {
                        try {
                            double num1 = Double.parseDouble(num1Str);
                            double num2 = Double.parseDouble(num2Str);
                            double suma = num2 - num1; // odejmowanie
                            editTextNumberDecimal4.setText("Wynik: " + suma);
                        } catch (NumberFormatException e) {
                            editTextNumberDecimal4.setText("Niepoprawne dane wejściowe!");
                        }
                    } else {
                        editTextNumberDecimal4.setText("Proszę wpisać obie liczby!");
                    }
                }
            });
            button4.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String num1Str = editTextNumberDecimal3.getText().toString();
                    String num2Str = editTextNumberDecimal2.getText().toString();

                    if (!num1Str.isEmpty() && !num2Str.isEmpty()) {
                        try {
                            double num1 = Double.parseDouble(num1Str);
                            double num2 = Double.parseDouble(num2Str);
                            double suma = num2 * num1;
                            editTextNumberDecimal4.setText("Wynik: " + suma);
                        } catch (NumberFormatException e) {
                            editTextNumberDecimal4.setText("Niepoprawne dane wejściowe!");
                        }
                    } else {
                        editTextNumberDecimal4.setText("Proszę wpisać obie liczby!");
                    }
                }
            });
            button2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String num1Str = editTextNumberDecimal3.getText().toString();
                    String num2Str = editTextNumberDecimal2.getText().toString();

                    if (!num1Str.isEmpty() && !num2Str.isEmpty()) {
                        try {
                            double num1 = Double.parseDouble(num1Str);
                            double num2 = Double.parseDouble(num2Str);
                            double suma = num2 / num1;
                            editTextNumberDecimal4.setText("Wynik: " + suma);
                        } catch (NumberFormatException e) {
                            editTextNumberDecimal4.setText("Niepoprawne dane wejściowe!");
                        }
                    }
                    if(Float.parseFloat(num1Str)==0){
                        editTextNumberDecimal4.setText("Nie wolno dzielić przez 0.");
                    }
                }
            });
            return insets;
        });
    }
}
