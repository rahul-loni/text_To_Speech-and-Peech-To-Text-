package com.example.texttospeech_speechtotext;

import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognitionService;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

public class MainActivity extends AppCompatActivity {
Button button;
EditText editText;
TextToSpeech textToSpeech;
ImageView imageView;
TextView textView;

private static final int REQUEST_CODE_SPEECH_INPUT=1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button=findViewById(R.id.btn);
        editText=findViewById(R.id.txt);

        imageView=findViewById(R.id.mic);
        textView=findViewById(R.id.mic_txt);


      textToSpeech=new TextToSpeech(getApplicationContext(),
              new TextToSpeech.OnInitListener() {
                  @Override
                  public void onInit(int status) {
                      if (status!=TextToSpeech.ERROR){
                          textToSpeech.setLanguage(Locale.ENGLISH);
                      }
                  }
              });
      button.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              textToSpeech.speak(editText.getText().toString(),
                      TextToSpeech.QUEUE_FLUSH,null);
          }
      });


      //Speech To Text
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Check if speech recognition is supported
                Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
                if (intent.resolveActivity(getPackageManager()) != null) {
                    intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
                    intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault());
                    intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak to text");

                    try {
                        startActivityForResult(intent, REQUEST_CODE_SPEECH_INPUT);
                    } catch (Exception e) {
                        Toast.makeText(MainActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Your device doesn't support speech input", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_SPEECH_INPUT) {
            if (resultCode == RESULT_OK && data != null) {
                ArrayList<String> result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
                textView.setText(Objects.requireNonNull(result).get(0));
            }
        }
    }

}