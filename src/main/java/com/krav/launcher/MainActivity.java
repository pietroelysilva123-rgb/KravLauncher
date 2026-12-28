package com.krav.launcher;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    // Troque pelo seu e-mail para receber os bugs
    static final String EMAIL = "seuemail@exemplo.com";
    LinearLayout tela;
    static final int CAQUI = Color.parseColor("#8A7D4A");
    static final int AZUL = Color.parseColor("#1D4E89");
    static final int AMARELO = Color.parseColor("#FFC928");

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout raiz = new LinearLayout(this);
        raiz.setOrientation(LinearLayout.VERTICAL);
        raiz.setBackgroundColor(CAQUI);

        tela = new LinearLayout(this);
        tela.setOrientation(LinearLayout.VERTICAL);
        tela.setPadding(32, 32, 32, 32);
        ScrollView rolagem = new ScrollView(this);
        rolagem.addView(tela);
        raiz.addView(rolagem, new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout abas = new LinearLayout(this);
        abas.setBackgroundColor(AZUL);
        aba(abas, "Início", v -> inicio());
        aba(abas, "Mods", v -> mods());
        aba(abas, "Ajuda", v -> ajuda());
        aba(abas, "Social", v -> social());
        raiz.addView(abas);

        setContentView(raiz);
        inicio();
    }

    void aba(LinearLayout barra, String nome, View.OnClickListener acao) {
        Button bt = new Button(this);
        bt.setText(nome);
        bt.setOnClickListener(acao);
        bt.setBackgroundColor(AZUL);
        bt.setTextColor(Color.WHITE);
        barra.addView(bt, new LinearLayout.LayoutParams(0, -2, 1));
    }

    void titulo(String texto) {
