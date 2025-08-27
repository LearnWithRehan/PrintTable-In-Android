package com.example.program_multiplication_table;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
EditText editText;
Button button;
TextView textView;
int ans = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
  editText = findViewById(R.id.editText);
  button = findViewById(R.id.button);
  textView = findViewById(R.id.textView);
  button.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.button){
           StringBuffer stringBuffer = new StringBuffer();
            String fs = editText.getText().toString();
            int n = Integer.parseInt(fs);
            for (int i =1; i<=10; i++){
                ans =(i*n);
                stringBuffer.append(n + " X "+ i + " =" + ans + "\n\n");
            }
            textView.setText(stringBuffer);
        }
    }
}