package com.katza.yoavfialkov;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvUserName;
    Button btnNumber;
    Button btnPlayAgain;
    EditText etNumber;
    int randomNum;
    int counter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        randomNum = (int)(Math.random() * 100) + 1;
        counter = 0;

        tvUserName = findViewById(R.id.tvUserName);
        etNumber = findViewById(R.id.etNumber);
        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        btnNumber = findViewById(R.id.btnNumber);

        btnPlayAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                randomNum = (int)(Math.random() * 100) + 1;
                counter = 0;
                etNumber.setEnabled(true);
                btnNumber.setEnabled(true);
                etNumber.setText("");
            }
        });

        btnNumber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String input = etNumber.getText().toString();

                if (input.isEmpty()) {
                    Toast.makeText(MainActivity.this, "אנא הכנס מספר לבדיקה", Toast.LENGTH_SHORT).show();
                    return;
                }

                counter++;
                int userNum = Integer.parseInt(etNumber.getText().toString());

                if (userNum > randomNum) {
                    Toast.makeText(MainActivity.this, "המספר גדול מדי", Toast.LENGTH_SHORT).show();
                } else if (userNum < randomNum) {
                    Toast.makeText(MainActivity.this, "המספר קטן מדי", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "כל הכבוד הצלחת לנחש ב- " + counter + " ניסיונות", Toast.LENGTH_LONG).show();
                    etNumber.setEnabled(false);  // נועל את תיבת הקלדת המספר
                    btnNumber.setEnabled(false); // נועל את כפתור "בדוק ניחוש"
                }
            }
        });
    }
}