package com.imalahov.homework1.project2;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.*;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText EditText;
    private SeekBar SeekBar;
    private TextView Size;
    private RadioGroup radioGroup;
    private CheckBox fat, italics;
    private Button Button;
    private String text = "";
    private int color = Color.BLACK;
    private int textStyle;
    private int size = 12;
    final static String STYLE = "style", COLOR = "color", SIZE = "size", TEXT = "text";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.settings_activity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText = findViewById(R.id.EditText);
        SeekBar = findViewById(R.id.SeekBar);
        Size = findViewById(R.id.SizeText);
        fat = findViewById(R.id.CheckBox1);
        italics = findViewById(R.id.CheckBox2);
        Button = findViewById(R.id.Button);
        radioGroup = findViewById(R.id.RadioGroup);

        EditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {}
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                text = s.toString();
            }
        });

        SeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                size = progress;
                updateSize(progress);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        fat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                updateTextStyle();
            }
        });

        italics.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                updateTextStyle();
            }
        });

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                if (checkedId == R.id.RadioButton1) {
                    color = Color.RED;
                }
                if (checkedId == R.id.RadioButton2) {
                    color = Color.GREEN;
                }
                if (checkedId == R.id.RadioButton3) {
                    color = Color.BLUE;
                }
            }
        });

        Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, PreviewActivity.class);

                intent.putExtra(SIZE, size);
                intent.putExtra(COLOR, color);
                intent.putExtra(STYLE, textStyle);
                intent.putExtra(TEXT, text);

                startActivity(intent);
            }
        });
    }

    private void updateTextStyle() {
        int style = Typeface.NORMAL;

        if (fat.isChecked() && italics.isChecked()) {
            style = Typeface.BOLD_ITALIC;
        } else if (fat.isChecked()) {
            style = Typeface.BOLD;
        } else if (italics.isChecked()) {
            style = Typeface.ITALIC;
        }

        textStyle = style;
    }

    private void updateSize(int s) {
        Size.setText(String.valueOf(s));
    }
}