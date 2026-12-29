package ru.naomipea.quizapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView feedback = findViewById(R.id.feedback);
        findViewById(R.id.xml).setOnClickListener(view -> feedback.setText(R.string.correct));
        findViewById(R.id.java).setOnClickListener(view -> feedback.setText(R.string.retry));
    }
}
