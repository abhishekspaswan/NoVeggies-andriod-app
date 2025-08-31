package com.example.NoVeggies;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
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

public class History_view extends AppCompatActivity {
    String id;
    ListView lv ;
    ArrayAdapter arrayAdapter;
    Globalclass ob = new Globalclass();
//    String iname[],irate[],iunit[],image[],msg[];
    String url = ob.ip + "historyview2.php";
    String iName[],iQty[],iAmt[],iCat[],msg[],image[];
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_view);
        lv = findViewById(R.id.lv2);


        Intent i = getIntent();
        id = i.getStringExtra("oid");
//        Toast.makeText(History_view.this, ""+id, Toast.LENGTH_SHORT).show();


        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {

                    @Override
                    public void onResponse(String response) {
//                                Toast.makeText(History_view.this, ""+response, Toast.LENGTH_SHORT).show();
                        if (response.trim().length() != 0) {

                            try {
                                JSONObject jsonObject = new JSONObject(response);
                                JSONArray result = jsonObject.getJSONArray("data1");//php key name
//
                                iName=new String[result.length()];
                                iAmt=new String[result.length()];
                                iQty=new String[result.length()];
                                iCat=new String[result.length()];
                                image=new String[result.length()];

                                msg=new String[result.length()];

                                for (int i = 0; i < result.length(); i++) {
                                    JSONObject jo = result.getJSONObject(i);

                                    iName[i] = jo.getString("i_name");
                                    iQty[i]= jo.getString("qty");
                                    iAmt[i] = jo.getString("amt");
                                    iCat[i] = jo.getString("i_category");
                                    image[i] = jo.getString("i_image");
                                    msg[i]="\n\nName: "+iName[i]+" \nQuantity: "+iQty[i]+" \nAmount: "+iAmt[i]+" \nCategory: "+iCat[i];
                                }
//                                        Toast.makeText(Orderhistory.this, ""+msg, Toast.LENGTH_LONG).show();
                                arrayAdapter=new ArrayAdapter(History_view.this, android.R.layout.simple_list_item_1, msg);
                                lv.setAdapter(arrayAdapter);

                            } catch (JSONException e) {
                                Toast.makeText(History_view.this, e.toString(), Toast.LENGTH_LONG).show();
                                Log.d("error1",e.toString());
                                e.printStackTrace();
                            }
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Toast.makeText(History_view.this, "" + error, Toast.LENGTH_LONG).show();
            }

        }) {

            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> data = new HashMap<>();
                data.put("id",id);
                return data;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);

    }

}
