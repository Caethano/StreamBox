package com.caethano.streambox;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

/**
 * Tela principal do StreamBox - AD2 de Programação para Dispositivos Móveis.
 *
 * Implementa uma interface semelhante à de um app de streaming de vídeo:
 * toolbar, textos, imagem central, barra de progresso (SeekBar),
 * controles de reprodução e barra de navegação inferior.
 *
 * A "reprodução" é simulada: um Handler avança a SeekBar 1 segundo
 * a cada segundo enquanto o botão play está ativo.
 */
public class MainActivity extends AppCompatActivity {

    private static final int PULO_SEGUNDOS = 10;

    // componentes da interface
    private SeekBar seekProgresso;
    private TextView txtTempoAtual;
    private TextView txtTempoTotal;
    private ImageView imgPlay;

    // controle da reprodução simulada
    private boolean reproduzindo = false;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable avancarUmSegundo = new Runnable() {
        @Override
        public void run() {
            if (!reproduzindo) return;
            int atual = seekProgresso.getProgress();
            if (atual >= seekProgresso.getMax()) {
                pausar();
                Toast.makeText(MainActivity.this, "Episódio finalizado", Toast.LENGTH_SHORT).show();
                return;
            }
            seekProgresso.setProgress(atual + 1);
            handler.postDelayed(this, 1000);
        }
    };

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

        inicializarViews();
        configurarListeners();
    }

    private void inicializarViews() {
        seekProgresso = findViewById(R.id.seekProgresso);
        txtTempoAtual = findViewById(R.id.txtTempoAtual);
        txtTempoTotal = findViewById(R.id.txtTempoTotal);
        imgPlay = findViewById(R.id.imgPlay);

        txtTempoTotal.setText(formatarTempo(seekProgresso.getMax()));
        txtTempoAtual.setText(formatarTempo(seekProgresso.getProgress()));
    }

    private void configurarListeners() {
        // play / pause
        imgPlay.setOnClickListener(v -> {
            if (reproduzindo) {
                pausar();
            } else {
                reproduzir();
            }
        });

        // voltar e avançar 10 segundos
        findViewById(R.id.imgVoltar10).setOnClickListener(v ->
                seekProgresso.setProgress(Math.max(0, seekProgresso.getProgress() - PULO_SEGUNDOS)));
        findViewById(R.id.imgAvancar10).setOnClickListener(v ->
                seekProgresso.setProgress(Math.min(seekProgresso.getMax(), seekProgresso.getProgress() + PULO_SEGUNDOS)));

        // a SeekBar atualiza o texto do tempo atual (pelo código ou arrastando)
        seekProgresso.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                txtTempoAtual.setText(formatarTempo(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        // botões da toolbar
        findViewById(R.id.imgCast).setOnClickListener(v -> mostrarMensagem(getString(R.string.desc_cast)));
        findViewById(R.id.imgBuscar).setOnClickListener(v -> mostrarMensagem(getString(R.string.desc_buscar)));

        // barra de navegação inferior
        findViewById(R.id.imgInicio).setOnClickListener(v -> mostrarMensagem(getString(R.string.inicio)));
        findViewById(R.id.imgMenuBuscar).setOnClickListener(v -> mostrarMensagem(getString(R.string.buscar)));
        findViewById(R.id.imgDownloads).setOnClickListener(v -> mostrarMensagem(getString(R.string.downloads)));
        findViewById(R.id.imgMais).setOnClickListener(v -> mostrarMensagem(getString(R.string.mais)));
    }

    private void reproduzir() {
        reproduzindo = true;
        imgPlay.setImageResource(R.drawable.ic_pause);
        handler.postDelayed(avancarUmSegundo, 1000);
    }

    private void pausar() {
        reproduzindo = false;
        imgPlay.setImageResource(R.drawable.ic_play);
        handler.removeCallbacks(avancarUmSegundo);
    }

    /** Converte segundos para o formato mm:ss */
    private String formatarTempo(int segundos) {
        return String.format(Locale.getDefault(), "%02d:%02d", segundos / 60, segundos % 60);
    }

    private void mostrarMensagem(String texto) {
        Toast.makeText(this, texto, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        pausar(); // não continua "reproduzindo" com o app em segundo plano
    }
}
