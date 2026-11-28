
package com.katza.yoavfialkov;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, SeekBar.OnSeekBarChangeListener {

    TextView tvUserName;
    Button btnSendMessage;
    Button btnFollow;
    Switch swVisible;
    SeekBar seekImage;
    ImageView ivProfile;
    ImageView ivIsrael;
    Button btnNumber;
    Button btnPlayAgain;
    EditText etNumber;
    int randomNum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        randomNum = (int)(Math.random()*100) + 1;

        tvUserName = findViewById(R.id.tvUserName);
        btnSendMessage = findViewById(R.id.btnSendMessage);
        btnFollow = findViewById(R.id.btnFollow);

        btnSendMessage.setOnClickListener(this);
        btnFollow.setOnClickListener(this);

        swVisible = findViewById(R.id.swVisible);
        swVisible.setOnCheckedChangeListener(this);

        seekImage = findViewById(R.id.seekImage);
        seekImage.setOnSeekBarChangeListener(this);

        ivProfile = findViewById(R.id.ivProfile);
        ivIsrael = findViewById(R.id.ivIsrael);

        etNumber = findViewById(R.id.etNumber);


        ivProfile.setAlpha(seekImage.getProgress() / 100f);
        ivIsrael.setAlpha(1f - seekImage.getProgress() / 100f);

        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        btnPlayAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                randomNum = (int)(Math.random()*100) + 1;
                int userNum = Integer.parseInt(etNumber.getText().toString());

                if (randomNum == userNum ) {
                    Toast.makeText(MainActivity.this, "good job , you are right , it took you ", Toast.LENGTH_SHORT).show();
                }else if (randomNum > userNum){
                    Toast.makeText(MainActivity.this, "you are wrong your number is too low", Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(MainActivity.this, "you are wrong your number is too high", Toast.LENGTH_SHORT).show();
                }

            }
        });


        btnNumber = findViewById(R.id.btnNumber);
        btnNumber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int userNum = Integer.parseInt(etNumber.getText().toString());
                if (randomNum == userNum ) {
                    Toast.makeText(MainActivity.this, "good job , you are right , it took you ", Toast.LENGTH_SHORT).show();
                }else if (randomNum > userNum){
                    Toast.makeText(MainActivity.this, "you are wrong your number is too low", Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(MainActivity.this, "you are wrong your number is too high", Toast.LENGTH_SHORT).show();
                }

            }
        });
    }

    @Override
    public void onClick(View v) {
        int viewId = v.getId();

        if (viewId == R.id.btnSendMessage) {
            Toast.makeText(this, R.string.opening_chat, Toast.LENGTH_SHORT).show();
        } else if (viewId == R.id.btnFollow) {
            Toast.makeText(this, R.string.started_following, Toast.LENGTH_SHORT).show();
            btnFollow.setText(R.string.following);
        }
    }

    @Override
    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {

        if (b) {
            btnSendMessage.setVisibility(VISIBLE);
        } else {
            btnSendMessage.setVisibility(INVISIBLE);
        }
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {

        ivProfile.setAlpha(i / 100f);
        ivIsrael.setAlpha(1f - i / 100f);

    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }
}
