package com.imalahov.homework1.project2;

import android.graphics.Typeface;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.*;
import android.content.Intent;
import android.content.Intent;
public class PreviewActivity extends AppCompatActivity {

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.preview_activity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity2), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView = findViewById(R.id.TextView);

        Intent intent = getIntent();
        String text = intent.getStringExtra("text");
        int color = intent.getIntExtra("color", 0);
        int style = intent.getIntExtra("style", Typeface.NORMAL);
        int size = intent.getIntExtra("size", 0);

        textView.setText(text);
        textView.setTypeface(Typeface.create("sans-serif", style));
        textView.setTextSize(size);
        textView.setTextColor(color);
    }
}
