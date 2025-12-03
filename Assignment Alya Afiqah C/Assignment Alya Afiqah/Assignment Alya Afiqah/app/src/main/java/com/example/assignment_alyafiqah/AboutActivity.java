package com.example.assignment_alyafiqah;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.assignment_alyafiqah.R;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        Toolbar toolbar = findViewById(R.id.toolbarAbout);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("About");
        }

        Button homeBtn = findViewById(R.id.btnHomeAbout);
        Button aboutBtn = findViewById(R.id.btnAboutPage);
        TextView githubLink = findViewById(R.id.githubLink);

        homeBtn.setOnClickListener(v ->
                startActivity(new Intent(AboutActivity.this, MainActivity.class)));

        aboutBtn.setOnClickListener(v -> {
            // stay here
        });

        githubLink.setOnClickListener(v -> {
            String url = "https://github.com/YourUsername/YourRepo";
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
