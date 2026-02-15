package com.example.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editA, editB, editX;
    private Button btnCalculate;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editA = findViewById(R.id.editA);
        editB = findViewById(R.id.editB);
        editX = findViewById(R.id.editX);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtResult = findViewById(R.id.txtResult);

        TextWatcher inputWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkInputs();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        editA.addTextChangedListener(inputWatcher);
        editB.addTextChangedListener(inputWatcher);
        editX.addTextChangedListener(inputWatcher);

        btnCalculate.setOnClickListener(v -> calculate());

        checkInputs();
    }

    private void checkInputs() {
        String sA = editA.getText().toString().trim();
        String sB = editB.getText().toString().trim();
        String sX = editX.getText().toString().trim();

        btnCalculate.setEnabled(!sA.isEmpty() && !sB.isEmpty() && !sX.isEmpty());
    }

    private void calculate() {
        try {
            double a = Double.parseDouble(editA.getText().toString());
            double b = Double.parseDouble(editB.getText().toString());
            double x = Double.parseDouble(editX.getText().toString());
            double y;

            if (x <= 9) {
                if (x == 0) {
                    txtResult.setText("Ошибка: x=0 (деление)");
                    return;
                }
                y = Math.pow(a + b, 2) / Math.pow(x, 2);
            } else {
                y = x * (Math.pow(a, 2) + Math.pow(b, 2));
            }
            txtResult.setText(String.format("%.2f", y));

        } catch (NumberFormatException e) {
            txtResult.setText("Ошибка данных");
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("saved_result", txtResult.getText().toString());
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        String restoredResult = savedInstanceState.getString("saved_result");
        txtResult.setText(restoredResult);
    }
}