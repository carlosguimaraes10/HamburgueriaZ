package com.example.hamburgueriaz;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int quantidade = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        atualizarLayout();
    }

    public void somar(View view) {
        quantidade++;
        atualizarLayout();
    }

    public void subtrair(View view) {
        if (quantidade > 1) {
            quantidade--;
        }
        atualizarLayout();
    }

    public void cliqueCheckBox(View view) {
        atualizarPrecoTotal();
    }

    private void atualizarLayout() {
        TextView qtd = findViewById(R.id.quantidade);
        qtd.setText(String.valueOf(quantidade));

        atualizarPrecoTotal();
    }

    private void atualizarPrecoTotal() {
        CheckBox baconCheck = findViewById(R.id.bacon);
        CheckBox queijoCheck = findViewById(R.id.queijo);
        CheckBox onionCheck = findViewById(R.id.onion);

        int precoFinal = calcularPreco(
                baconCheck.isChecked(),
                queijoCheck.isChecked(),
                onionCheck.isChecked()
        );

        TextView totalView = findViewById(R.id.total);
        totalView.setText("Total: R$ " + precoFinal);
    }

    private int calcularPreco(boolean bacon, boolean queijo, boolean onion) {
        int precoBase = 20;

        if (bacon) precoBase += 2;
        if (queijo) precoBase += 2;
        if (onion) precoBase += 3;

        return precoBase * quantidade;
    }

    public void enviarPedido(View view) {

        EditText nomeCampo = findViewById(R.id.nome);
        String nome = nomeCampo.getText().toString().trim();

        if (nome.isEmpty()) {
            Toast.makeText(this, "Digite seu nome", Toast.LENGTH_SHORT).show();
            return;
        }

        CheckBox baconCheck = findViewById(R.id.bacon);
        CheckBox queijoCheck = findViewById(R.id.queijo);
        CheckBox onionCheck = findViewById(R.id.onion);

        boolean bacon = baconCheck.isChecked();
        boolean queijo = queijoCheck.isChecked();
        boolean onion = onionCheck.isChecked();

        int precoFinal = calcularPreco(bacon, queijo, onion);

        String resumo = "Nome: " + nome +
                "\nBacon: " + (bacon ? "Sim" : "Não") +
                "\nQueijo: " + (queijo ? "Sim" : "Não") +
                "\nOnion Rings: " + (onion ? "Sim" : "Não") +
                "\nQuantidade: " + quantidade +
                "\nPreço Final: R$ " + precoFinal;

        TextView resumoView = findViewById(R.id.resumo);
        resumoView.setText(resumo);

        // Intent para e-mail
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + nome);
        intent.putExtra(Intent.EXTRA_TEXT, resumo);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "Nenhum app de e-mail encontrado", Toast.LENGTH_SHORT).show();
        }
    }
}