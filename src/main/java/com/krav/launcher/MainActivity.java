package com.krav.launcher;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    // Troque pelo seu e-mail para receber os bugs
    static final String EMAIL = "seuemail@exemplo.com";
    LinearLayout tela;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout raiz = new LinearLayout(this);
        raiz.setOrientation(LinearLayout.VERTICAL);
        raiz.setPadding(32, 32, 32, 32);

        tela = new LinearLayout(this);
        tela.setOrientation(LinearLayout.VERTICAL);
        ScrollView rolagem = new ScrollView(this);
        rolagem.addView(tela);
        raiz.addView(rolagem, new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout abas = new LinearLayout(this);
        aba(abas, "Início", v -> inicio());
        aba(abas, "Mods", v -> mods());
        aba(abas, "Ajuda", v -> ajuda());
        raiz.addView(abas);

        setContentView(raiz);
        inicio();
    }

    void aba(LinearLayout barra, String nome, View.OnClickListener acao) {
        Button bt = new Button(this);
        bt.setText(nome);
        bt.setOnClickListener(acao);
        barra.addView(bt, new LinearLayout.LayoutParams(0, -2, 1));
    }

    void titulo(String texto) {
        tela.removeAllViews();
        TextView t = new TextView(this);
        t.setText(texto);
        t.setTextSize(28);
        tela.addView(t);
    }

    void botao(String nome, View.OnClickListener acao) {
        Button bt = new Button(this);
        bt.setText(nome);
        bt.setOnClickListener(acao);
        tela.addView(bt);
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

    void ajuda() {
        titulo("Ajuda e bugs");
        EditText campo = new EditText(this);
        campo.setHint("Descreva o problema");
        campo.setMinLines(4);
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
