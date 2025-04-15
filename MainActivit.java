package com.example.countdowntimer;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText inputHours, inputMinutes, inputSeconds;
    TextView timerText;
    Button startButton, resetButton;
    ProgressBar progressBar;
    CountDownTimer countDownTimer;
    long timeInMillis = 0;
    boolean timerRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputHours = findViewById(R.id.inputHours);
        inputMinutes = findViewById(R.id.inputMinutes);
        inputSeconds = findViewById(R.id.inputSeconds);
        timerText = findViewById(R.id.timerText);
        startButton = findViewById(R.id.startButton);
        resetButton = findViewById(R.id.resetButton);
        progressBar = findViewById(R.id.progressBar);

        startButton.setOnClickListener(v -> {
            if (!timerRunning) {
                startStopTimer();
            } else {
                pauseTimer();
            }
        });

        resetButton.setOnClickListener(v -> resetTimer());
    }

    private void startStopTimer() {
        String hoursInput = inputHours.getText().toString();
        String minutesInput = inputMinutes.getText().toString();
        String secondsInput = inputSeconds.getText().toString();

        if (TextUtils.isEmpty(hoursInput) || TextUtils.isEmpty(minutesInput) || TextUtils.isEmpty(secondsInput)) {
            Toast.makeText(this, "Please enter time", Toast.LENGTH_SHORT).show();
            return;
        }

        long hours = Long.parseLong(hoursInput);
        long minutes = Long.parseLong(minutesInput);
        long seconds = Long.parseLong(secondsInput);

        if (hours < 0 || hours > 23 || minutes < 0 || minutes > 59 || seconds < 0 || seconds > 59) {
            Toast.makeText(this, "Invalid time format", Toast.LENGTH_SHORT).show();
            return;
        }

        timeInMillis = (hours * 3600 + minutes * 60 + seconds) * 1000;
        progressBar.setMax((int) timeInMillis);
        progressBar.setProgress(0);
        startTimer();
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timerRunning = true;
                startButton.setText("Pause Timer");
                long totalSeconds = millisUntilFinished / 1000;
                long hours = totalSeconds / 3600;
                long minutes = (totalSeconds % 3600) / 60;
                long seconds = totalSeconds % 60;

                String timeLeft = String.format("%02d:%02d:%02d", hours, minutes, seconds);
                timerText.setText(timeLeft);
                progressBar.setProgress((int) (timeInMillis - millisUntilFinished));
            }

            @Override
            public void onFinish() {
                timerRunning = false;
                timerText.setText("Done!");
                startButton.setText("Start Timer");
                progressBar.setProgress(progressBar.getMax());
            }
        }.start();
    }

    private void pauseTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            timerRunning = false;
            startButton.setText("Start Timer");
        }
    }

    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        timerRunning = false;
        timeInMillis = 0;
        timerText.setText("00:00:00");
        inputHours.setText("");
        inputMinutes.setText("");
        inputSeconds.setText("");
        startButton.setText("Start Timer");
        progressBar.setProgress(0);
    }
}
