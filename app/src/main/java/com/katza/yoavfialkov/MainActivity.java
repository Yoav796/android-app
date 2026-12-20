package com.katza.yoavfialkov;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvUserName;
    TextView tvFeedback;
    Button btnNumber;
    Button btnPlayAgain;
    EditText etNumber;
    Button btnPlus10;
    Button btnMinus10;
    ImageView imgTrophy;
    int randomNum;
    int counter;
    int userNum;

    Button btnReset;

    EditText minimum;

    EditText maximum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initViews();

        setListeners();

        newGame();
    }

    private void newGame() {

        String maxStr = maximum.getText().toString().trim();
        String minStr = minimum.getText().toString().trim();

        if (maxStr.isEmpty() || minStr.isEmpty()) {
            Toast.makeText(MainActivity.this, "אנא הכנס מינימום ומקסימום", Toast.LENGTH_SHORT).show();
            return;
        }

        int maximum2 = Integer.parseInt(maxStr);
        int minimum2 = Integer.parseInt(minStr);
        int average = (maximum2 + minimum2) / 2;

        randomNum = (int) (Math.random() * (maximum2 - minimum2 + 1)) + minimum2;
        counter = 0;

        etNumber.setEnabled(true);
        btnNumber.setEnabled(true);
        btnPlus10.setEnabled(true);
        btnMinus10.setEnabled(true);

        etNumber.setText(String.valueOf(average));

        tvFeedback.setText("נחש מספר בין המספרים שנתת");
        tvFeedback.setTextColor(Color.WHITE);

        imgTrophy.setVisibility(View.GONE);
    }

    private void setListeners() {
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                etNumber.setEnabled(false);
                btnNumber.setEnabled(false);
                btnPlus10.setEnabled(false);
                btnMinus10.setEnabled(false);
                imgTrophy.setVisibility(View.GONE);

                tvFeedback.setText("נחש מספר בין המספרים שנתת");
                tvFeedback.setTextColor(Color.WHITE);

            }
        });



        //כשלוחצים על שחק שוב
        btnPlayAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                newGame();


            }
        });


        //כשלוחצים על ניחוש
        btnNumber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String input = etNumber.getText().toString().trim();

                if (input.isEmpty()) {
                    Toast.makeText(MainActivity.this, "אנא הכנס מספר לבדיקה", Toast.LENGTH_SHORT).show();
                    return;
                }

                counter++;
                userNum = Integer.parseInt(input);

                //במקרה שצריך לסיים את הלולאה
                if (userNum == randomNum) {
                    tvFeedback.setText("כל הכבוד הצלחת לנחש ב- " + counter + " ניסיונות");
                    tvFeedback.setTextColor(Color.GREEN);
                    etNumber.setEnabled(false);
                    btnNumber.setEnabled(false);
                    btnPlus10.setEnabled(false);
                    btnMinus10.setEnabled(false);
                    imgTrophy.setVisibility(View.VISIBLE);
                    return;
                }

                if (counter >= 10) {
                    tvFeedback.setText("עברו 10 ניסיונות, המספר היה " + randomNum);
                    tvFeedback.setTextColor(Color.RED);
                    etNumber.setEnabled(false);
                    btnNumber.setEnabled(false);
                    btnPlus10.setEnabled(false);
                    btnMinus10.setEnabled(false);
                    return;
                }

                //אם צריך להמשיך את הלולאה
                int distance = Math.abs(userNum - randomNum);
                String proximity;
                if (distance <= 5) {
                    proximity = "רותח";
                } else if (distance <= 10) {
                    proximity = "חם";
                } else if (distance <= 20) {
                    proximity = "קר";
                } else {
                    proximity = "קפוא";
                }

                if (userNum > randomNum) {
                    tvFeedback.setText("המספר גדול מדי, " + proximity);
                } else {
                    tvFeedback.setText("המספר קטן מדי, " + proximity);
                }
                tvFeedback.setTextColor(Color.RED);
            }
        });

        // כפתור הוספת 10
        btnPlus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String input = etNumber.getText().toString().trim();

                int current;
                if (input.isEmpty()) {
                    current = 0;
                } else {
                    current = Integer.parseInt(input);
                }

                int updated = current + 10;

                if (updated > 100) {
                    updated = 100;
                }
                if (updated < 1) {
                    updated = 1;
                }

                etNumber.setText(String.valueOf(updated));
            }
        });

        // כפתור הפחתת 10
        btnMinus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String input = etNumber.getText().toString().trim();

                int current;
                if (input.isEmpty()) {
                    current = 1;
                } else {
                    current = Integer.parseInt(input);
                }

                int updated = current - 10;

                if (updated < 1) {
                    updated = 1;
                }
                if (updated > 100) {
                    updated = 100;
                }

                etNumber.setText(String.valueOf(updated));
            }
        });
    }

    private void initViews() {

        tvUserName = findViewById(R.id.tvUserName);
        tvFeedback = findViewById(R.id.tvFeedback);
        etNumber = findViewById(R.id.etNumber);
        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        btnNumber = findViewById(R.id.btnNumber);
        btnMinus10 = findViewById(R.id.btnMinus10);
        btnPlus10 = findViewById(R.id.btnPlus10);
        imgTrophy = findViewById(R.id.imageView);



        minimum = findViewById(R.id.minimum);
        maximum = findViewById(R.id.maximum);

        btnReset = findViewById(R.id.btnReset);

    }
}