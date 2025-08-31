package com.example.NoVeggies;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Welcomepage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcomepage);
    }

    public void registration(View view) {
        Intent i = new Intent(Welcomepage.this, Registration.class);
        startActivity(i);
    }



    public void login_done(View view) {
        Intent i = new Intent(Welcomepage.this, Login.class);
        startActivity(i);
    }
}