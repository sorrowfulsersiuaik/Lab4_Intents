package com.example.lab4_intents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvName = findViewById(R.id.tvName);
        DatePicker datePicker = findViewById(R.id.datePicker);
        Button btnOk = findViewById(R.id.btnOk);

        String name = getIntent().getStringExtra("name");
        tvName.setText("Привет, " + name);

        btnOk.setOnClickListener(v -> {

            int year = datePicker.getYear();
            int month = datePicker.getMonth();
            int day = datePicker.getDayOfMonth();

            // диалог выбора времени
            android.app.TimePickerDialog timePicker = new android.app.TimePickerDialog(
                    this,
                    (view, hourOfDay, minute) -> {

                        java.util.Calendar calendar = java.util.Calendar.getInstance();
                        calendar.set(year, month, day, hourOfDay, minute);

                        long millis = calendar.getTimeInMillis();

                        Intent result = new Intent();
                        result.putExtra("date", millis);

                        setResult(RESULT_OK, result);
                        finish();
                    },
                    12, 0, true
            );

            timePicker.show();
        });
    }
}