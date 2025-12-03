package com.example.assignment_alyafiqah;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.assignment_alyafiqah.R;

public class MainActivity extends AppCompatActivity {

    EditText vehiclePrice, downPayment, loanPeriod, interestRate;
    Button calcBtn;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar2);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null)
            getSupportActionBar().setTitle("Loan Calculator");

        Button homeBtn = findViewById(R.id.btnHome);
        Button aboutBtn = findViewById(R.id.btnAbout);

        homeBtn.setOnClickListener(v -> {
            // stay here
        });

        aboutBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AboutActivity.class)));

        vehiclePrice = findViewById(R.id.inputVehiclePrice);
        downPayment = findViewById(R.id.inputDownPayment);
        loanPeriod = findViewById(R.id.inputLoanPeriod);
        interestRate = findViewById(R.id.inputInterestRate);
        calcBtn = findViewById(R.id.calcBtn);
        resultText = findViewById(R.id.resultText);

        calcBtn.setOnClickListener(v -> calculateLoan());
    }

    private void calculateLoan() {
        try {
            double price = Double.parseDouble(vehiclePrice.getText().toString());
            double down = Double.parseDouble(downPayment.getText().toString());
            double year = Double.parseDouble(loanPeriod.getText().toString());
            double rate = Double.parseDouble(interestRate.getText().toString());

            double loan = price - down;
            double interest = loan * (rate / 100) * year;
            double total = loan + interest;
            double monthly = total / (year * 12);

            resultText.setText(
                    "Loan Amount: RM " + String.format("%.2f", loan) +
                            "\nTotal Interest: RM " + String.format("%.2f", interest) +
                            "\nTotal Payment: RM " + String.format("%.2f", total) +
                            "\nMonthly Payment: RM " + String.format("%.2f", monthly)
            );

        } catch (Exception e) {
            resultText.setText("Please enter valid numbers");
        }
    }
}
