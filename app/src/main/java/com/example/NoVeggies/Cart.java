package com.example.NoVeggies;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;


public class Cart extends AppCompatActivity {
    String code ,name , rate ,unit ,category , amt;
    String qty;
     int img;
    String icode,iname,iunit,icategory,irate,itotal;
    String iqty;
    int globalCnt;
    RecyclerView cartview;
    Cartadapter cartAdapter;
    RecyclerView.LayoutManager layoutManager;
    private com.example.NoVeggies.Cartadapter Cartadapter;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        cartview = findViewById(R.id.recyclerView1);



        layoutManager = new LinearLayoutManager(Cart.this, LinearLayoutManager.VERTICAL, false);

        cartview.setLayoutManager(layoutManager);
        carthandle();


    }
    public void carthandle()
    {
        cartAdapter = new Cartadapter(Cart.this,
                ((Globalclass)getApplication()).img,
                ((Globalclass)getApplication()).icode,
                ((Globalclass)getApplication()).iname,
                ((Globalclass)getApplication()).iunit,
                ((Globalclass)getApplication()).icategory,
                ((Globalclass)getApplication()).irate,
                ((Globalclass)getApplication()).tot_quty,
                ((Globalclass)getApplication()).amt,
                ((Globalclass)getApplication()).count );

        cartview.setAdapter(cartAdapter);

        cartview.setHasFixedSize(true);


    }
     public void back(View view) {
        Intent i = new Intent(Cart.this, DispImg.class);
        startActivity(i);
    }

    public void ordernow2(View view) {
        Intent i = new Intent(Cart.this, Order.class);
        startActivity(i);
    }
}