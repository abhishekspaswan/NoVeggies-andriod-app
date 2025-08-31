package com.example.NoVeggies;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class Dashbord extends AppCompatActivity {
TextView tv;
    String cat_name;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashbord);
        tv = findViewById(R.id.txt_welcome);


        tv.append("Welcome "+"  "+((Globalclass) this.getApplication()).c_name );
    }
    public void oredernow1(View view) {
        Intent i = new Intent(Dashbord.this, DispImg.class);
        startActivity(i);
        ;
    }



    public void history(View view) {
        Intent i=new Intent(Dashbord.this,Orderhistory.class);
           startActivity(i);
    }

    public void logout(View view) {
        ((Globalclass) getApplication()).count = 0;
        Intent i=new Intent(Dashbord.this,Welcomepage.class);
        startActivity(i);
    }
    public void chicken(View view) {
        cat_name = "chicken";
        startTargetActivity(cat_name);
    }
    public void seawaterfish(View view) {
         cat_name = "Seawater Fish";
         startTargetActivity(cat_name);
    }


    public void freshwaterfish(View view) {
        cat_name = "Freshwater Fish";
        startTargetActivity(cat_name);
    }

    public void eggs(View view) {
        cat_name = "Eggs";
        startTargetActivity(cat_name);
    }
    private void startTargetActivity(String cat_name) {

        Intent intent = new Intent(Dashbord.this, Category_items.class);

        intent.putExtra("cat_name", cat_name);
        startActivity(intent);
}
}