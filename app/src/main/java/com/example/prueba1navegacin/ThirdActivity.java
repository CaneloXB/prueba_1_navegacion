package com.example.prueba1navegacin;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.media.MediaPlayer;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Locale;

public class ThirdActivity extends AppCompatActivity {
    private ImageView imgViewJv, imgGatoJv;
    private ImageButton imgBtnGatoJv;
    private Button btnContJv;
    private TextView txtArrJv;
    private MediaPlayer mpGatoJv;
    private TextToSpeech tts;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_third);
        imgBtnGatoJv = findViewById(R.id.imgBtnGatoXML);
        imgGatoJv = findViewById(R.id.imgGatoXML);
        imgViewJv = findViewById(R.id.imgViwXML);
        btnContJv = findViewById(R.id.btnContXML);
        mpGatoJv = MediaPlayer.create(this, R.raw.miau);
        // Inicializar TextToSpeech
        tts = new TextToSpeech(this, new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status == TextToSpeech.SUCCESS) {
                    // Configurar idioma
                    int result = tts.setLanguage(new Locale("es", "MX"));

                    if (result != TextToSpeech.LANG_MISSING_DATA &&
                            result != TextToSpeech.LANG_NOT_SUPPORTED) {
                        // Reproducir instrucción al iniciar
                        tts.speak("Tung Tung Sahur",
                                TextToSpeech.QUEUE_FLUSH, null, null);
                    }
                }
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    protected void onDestroy() {
        // Liberar recursos
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}