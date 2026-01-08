package com.example.firstandroidproject;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    // Declare UI elements
    TextView dateResult, dateResult2;
    Button btnDate, btnTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI components with IDs from XML
        dateResult = findViewById(R.id.dateResult);
        dateResult2 = findViewById(R.id.dateResult2);
        btnDate = findViewById(R.id.btnDate);
        btnTime = findViewById(R.id.btnTime);

        // Set click listener for "Pick First Date" button
        btnDate.setOnClickListener(v -> showDatePicker(dateResult));

        // Set click listener for "Pick Second Date" button
        btnTime.setOnClickListener(v -> showDatePicker(dateResult2));
    }

    // Method to show DatePickerDialog and display selected date
    private void showDatePicker(TextView targetTextView) {
        // Get current date
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH); // Note: Month is 0-based
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        // Create and show DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                MainActivity.this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    // Set selected date in the TextView
                    String selectedDate = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    targetTextView.setText(selectedDate);
                },
                year, month, day
        );

        datePickerDialog.show();
    }
}
