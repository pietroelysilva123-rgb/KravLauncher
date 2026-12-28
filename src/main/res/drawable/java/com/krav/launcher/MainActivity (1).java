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
        tela.removeAllViews();
        TextView t = new TextView(this);
        t.setText(texto);
        t.setTextSize(28);
        t.setTextColor(Color.WHITE);
        tela.addView(t);
    }

    void botao(String nome, View.OnClickListener acao) {
        Button bt = new Button(this);
        bt.setText(nome);
        bt.setOnClickListener(acao);
        GradientDrawable fundo = new GradientDrawable();
        fundo.setColor(AMARELO);
        fundo.setCornerRadius(30);
        bt.setBackground(fundo);
        bt.setTextColor(Color.BLACK);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = 24;
        tela.addView(bt, lp);
    }

    void aviso(String texto) {
        Toast.makeText(this, texto, Toast.LENGTH_LONG).show();
    }

    void inicio() {
        titulo("Krav Launcher");
        botao("Entrar com Discord (em breve)", v -> aviso("Vem na próxima versão"));
        botao("Abrir Among Us", v -> {
            Intent i = getPackageManager()
                    .getLaunchIntentForPackage("com.innersloth.spacemafia");
            if (i != null) startActivity(i);
            else aviso("Among Us não está instalado");
        });
    }

    void mods() {
        titulo("Mods");
        botao("Nenhum mod publicado ainda", v -> aviso("Em breve"));
    }

    void social() {
        titulo("Social");
        botao("Servidor do Discord", v -> abrirLink("https://discord.gg/YjN9k8PY8"));
        botao("Canal no YouTube", v -> abrirLink("https://youtube.com/@krav-s4u"));
    }

    void abrirLink(String link) {
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(link))); }
        catch (Exception e) { aviso("Não consegui abrir o link"); }
    }

    void ajuda() {
        titulo("Ajuda e bugs");
        EditText campo = new EditText(this);
        campo.setHint("Descreva o problema");
        campo.setMinLines(4);
        campo.setTextColor(Color.WHITE);
        campo.setHintTextColor(Color.LTGRAY);
        tela.addView(campo);
        botao("Enviar", v -> {
            Intent i = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:"));
            i.putExtra(Intent.EXTRA_EMAIL, new String[]{EMAIL});
            i.putExtra(Intent.EXTRA_SUBJECT, "Bug no Krav Launcher");
            i.putExtra(Intent.EXTRA_TEXT, campo.getText().toString());
            try { startActivity(i); }
            catch (Exception e) { aviso("Nenhum app de e-mail encontrado"); }
        });
    }
}
