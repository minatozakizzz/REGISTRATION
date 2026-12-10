package com.example.registration;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class confirmation extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_confirmation2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent incoming = getIntent();
        String name = incoming.getStringExtra(MainActivity.EXTRA_NAME);
        String address = incoming.getStringExtra(MainActivity.EXTRA_ADDRESS);
        String email = incoming.getStringExtra(MainActivity.EXTRA_EMAIL);
        String contact = incoming.getStringExtra(MainActivity.EXTRA_CONTACT);

        ((TextView) findViewById(R.id.tvConfirmFullName)).setText(valueOrEmpty(name));
        String summary = valueOrEmpty(name) + "\n"
                + valueOrEmpty(address) + "\n"
                + valueOrEmpty(email) + "\n"
                + valueOrEmpty(contact);
        ((TextView) findViewById(R.id.tvSummaryDetails)).setText(summary);

        Button home = findViewById(R.id.btnHome);
        home.setOnClickListener(view -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private String valueOrEmpty(String value) {
        return value == null ? "" : value;
    }
}
