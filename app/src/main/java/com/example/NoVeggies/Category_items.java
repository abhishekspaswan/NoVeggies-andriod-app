package com.example.NoVeggies;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Category_items extends AppCompatActivity {
    String cat;
    Categoryadapter categoryView;
    RecyclerView.LayoutManager layoutManager;
    Categoryadapter categoryadapter;
    Globalclass ob = new Globalclass();
    RecyclerView recyclerViewcat;
    String url = ob.ip+"cat_read.php";
    String icode[] , iname[],irate[], iunit[] , icategory[],idescription[],msg[];
    int imgid[];

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_items);
        recyclerViewcat=findViewById(R.id.ViewCategory);
        layoutManager = new GridLayoutManager(this,2);
        recyclerViewcat.setLayoutManager(layoutManager);

        Intent i=getIntent();
        cat=i.getStringExtra("cat_name");
//        Toast.makeText(this, ""+cat, Toast.LENGTH_SHORT).show();
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {

                    @Override
                    public void onResponse(String response) {
//                                Toast.makeText(Category_items.this, ""+response, Toast.LENGTH_SHORT).show();
                        if (response.trim().length() != 0) {

                            try {
                                JSONObject jsonObject = new JSONObject(response);
                                JSONArray result = jsonObject.getJSONArray("data1");//php key name
//
                                icode = new String[result.length()];
                                iname = new String[result.length()];
                                irate = new String[result.length()];
                                imgid = new int[result.length()];
                                icategory = new String[result.length()];
                                iunit = new String[result.length()];
                                idescription = new String[result.length()];
                                for (int i = 0; i < result.length(); i++) {
                                    JSONObject jsonObaject = result.getJSONObject(i);

                                    String code = jsonObaject.getString("icode");
                                    String name = jsonObaject.getString("i_name");
                                    String rate = jsonObaject.getString("i_rate");
                                    String  unit = jsonObaject.getString("i_unit");
                                    String image = jsonObaject.getString("i_image");
                                    String category = jsonObaject.getString("i_category");
                                    String description = jsonObaject.getString("i_description");

                                    icode[i] = code;
                                    iname[i] = name;
                                    irate[i] = rate;
                                    iunit[i] = unit;
                                    icategory[i] = category;
                                    idescription[i]=description;
                                    int sid = getResources().getIdentifier(image, "drawable", getPackageName());
                                    imgid[i] = sid;


//                                    msg[i]=code+"-"+name+"-"+rate+"-"+unit+ "-"+"-"+image+ "-"+"-"+category+ "-"+description+"-"+imgid[i];
                                }
                            categoryadapter=new Categoryadapter(Category_items.this, icode,imgid,iname,irate,iunit,icategory,idescription);
                                recyclerViewcat.setAdapter(categoryadapter);
                                recyclerViewcat.setHasFixedSize(true);
//                                        Toast.makeText(Category_items.this, ""+icode[1], Toast.LENGTH_LONG).show();


                            } catch (JSONException e) {
//                                Toast.makeText(Viewcategory.this, e.toString(), Toast.LENGTH_SHORT).show();
                                Log.d("error1",e.toString());
                                e.printStackTrace();
                            }
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Toast.makeText(Category_items.this, "" + error, Toast.LENGTH_LONG).show();
            }

        }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> data = new HashMap<>();
                data.put("cat", cat);
                return data;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);

    }
}
