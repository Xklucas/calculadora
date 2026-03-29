package com.example.calculadora;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editValor1, editValor2;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editValor1   = findViewById(R.id.editValor1);
        editValor2   = findViewById(R.id.editValor2);
        tvResultado  = findViewById(R.id.tvResultado);

        Button btnSomar      = findViewById(R.id.btnSomar);
        Button btnSubtrair   = findViewById(R.id.btnSubtrair);
        Button btnMultiplicar = findViewById(R.id.btnMultiplicar);
        Button btnDividir    = findViewById(R.id.btnDividir);

        btnSomar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular('+');
            }
        });

        btnSubtrair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular('-');
            }
        });

        btnMultiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular('*');
            }
        });

        btnDividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular('/');
            }
        });
    }

    @SuppressLint("SetTextI18n")
    private void calcular(char operador) {
        String strValor1 = editValor1.getText().toString().trim();
        String strValor2 = editValor2.getText().toString().trim();

        // Verifica se os campos estão preenchidos
        if (strValor1.isEmpty() || strValor2.isEmpty()) {
            Toast.makeText(this, "Por favor, preencha os dois valores.", Toast.LENGTH_SHORT).show();
            return;
        }

        double valor1, valor2;

        try {
            valor1 = Double.parseDouble(strValor1);
            valor2 = Double.parseDouble(strValor2);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Valores inválidos.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Verifica divisão por zero
        if (operador == '/' && valor2 == 0) {
            tvResultado.setText("O Resultado é: ERRO (divisão por zero)");
            return;
        }

        double resultado;

        switch (operador) {
            case '+':
                resultado = valor1 + valor2;
                break;
            case '-':
                resultado = valor1 - valor2;
                break;
            case '*':
                resultado = valor1 * valor2;
                break;
            case '/':
                resultado = valor1 / valor2;
                break;
            default:
                return;
        }

        // Exibe inteiro quando possível, decimal quando necessário
        if (resultado == (long) resultado) {
            tvResultado.setText("O Resultado é: " + (long) resultado);
        } else {
            tvResultado.setText("O Resultado é: " + resultado);
        }
    }
}