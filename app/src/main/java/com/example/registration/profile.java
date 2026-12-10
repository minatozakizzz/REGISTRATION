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

public class profile extends AppCompatActivity {

    private String name;
    private String address;
    private String email;
    private String contact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_profile1);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent incoming = getIntent();
        name = incoming.getStringExtra(MainActivity.EXTRA_NAME);
        address = incoming.getStringExtra(MainActivity.EXTRA_ADDRESS);
        email = incoming.getStringExtra(MainActivity.EXTRA_EMAIL);
        contact = incoming.getStringExtra(MainActivity.EXTRA_CONTACT);

        ((TextView) findViewById(R.id.tvProfileFullName)).setText(valueOrEmpty(name));
        ((TextView) findViewById(R.id.tvProfileAddress)).setText(valueOrEmpty(address));
        ((TextView) findViewById(R.id.tvProfileEmail)).setText(valueOrEmpty(email));
        ((TextView) findViewById(R.id.tvProfileContact)).setText(valueOrEmpty(contact));

        Button confirm = findViewById(R.id.btnConfirm);
        confirm.setOnClickListener(view -> {
            Intent intent = new Intent(this, confirmation.class);
            intent.putExtra(MainActivity.EXTRA_NAME, name);
            intent.putExtra(MainActivity.EXTRA_ADDRESS, address);
            intent.putExtra(MainActivity.EXTRA_EMAIL, email);
            intent.putExtra(MainActivity.EXTRA_CONTACT, contact);
            startActivity(intent);
        });
    }

    private String valueOrEmpty(String value) {
        return value == null ? "" : value;
    }
}
