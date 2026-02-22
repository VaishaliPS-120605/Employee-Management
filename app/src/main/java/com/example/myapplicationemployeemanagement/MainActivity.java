package com.example.myapplicationemployeemanagement;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etID;
    private Spinner spinnerDept;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        etName = findViewById(R.id.etName);
        etID = findViewById(R.id.etID);
        spinnerDept = findViewById(R.id.spinnerDept);
        Button btnSave = findViewById(R.id.btnSave);

        // Setup Department Spinner
        String[] departments = {"Sales", "IT", "HR", "Marketing"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, departments);
        spinnerDept.setAdapter(adapter);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            Toast.makeText(this, "Saved: " + name, Toast.LENGTH_SHORT).show();
        });

        // Employee 1: David Brown
        findViewById(R.id.btnCallEmp1).setOnClickListener(v -> showConfirmCallDialog("David Brown", "1234567890"));
        findViewById(R.id.btnSmsEmp1).setOnClickListener(v -> sendSms("1234567890", "Hello David"));

        // Employee 2: Sarah Lee
        findViewById(R.id.btnCallEmp2).setOnClickListener(v -> showConfirmCallDialog("Sarah Lee", "2345678901"));
        findViewById(R.id.btnEmailEmp2).setOnClickListener(v -> sendEmail("sarah@company.com", "Work Query"));

        // Employee 3: John Doe
        findViewById(R.id.btnCallEmp3).setOnClickListener(v -> showConfirmCallDialog("John Doe", "3456789012"));
        findViewById(R.id.btnSmsEmp3).setOnClickListener(v -> sendSms("3456789012", "Hello John"));

        // Employee 4: Jane Smith
        findViewById(R.id.btnCallEmp4).setOnClickListener(v -> showConfirmCallDialog("Jane Smith", "4567890123"));
        findViewById(R.id.btnEmailEmp4).setOnClickListener(v -> sendEmail("jane@company.com", "Meeting Update"));

        // Bottom Buttons
        findViewById(R.id.btnDialAcc).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:9998887776"));
            startActivity(intent);
        });

        findViewById(R.id.btnSendEmailBottom).setOnClickListener(v -> sendEmail("admin@company.com", "General Query"));
    }

    private void showConfirmCallDialog(String name, String phoneNumber) {
        new AlertDialog.Builder(this)
                .setTitle("Confirm Call")
                .setMessage("Do you want to call " + name + "?")
                .setPositiveButton("Call", (dialog, which) -> {
                    Intent intent = new Intent(Intent.ACTION_DIAL);
                    intent.setData(Uri.parse("tel:" + phoneNumber));
                    startActivity(intent);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void sendSms(String phoneNumber, String message) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("sms:" + phoneNumber));
        intent.putExtra("sms_body", message);
        startActivity(intent);
    }

    private void sendEmail(String email, String subject) {
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        startActivity(intent);
    }
}
