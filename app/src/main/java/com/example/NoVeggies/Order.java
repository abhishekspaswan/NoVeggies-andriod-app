package com.example.NoVeggies;

import static android.text.TextUtils.substring;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.WindowDecorActionBar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.RetryPolicy;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Order extends AppCompatActivity {
    TextView totqty ,orderid ,cid,cname ,cemail,cphoneno,totalamt;
    int totamt = 0;
    EditText caddress;
    String phone_no , orderno;
    String sms ,id;
    private static final int PERMISSION_REQUEST_CODE =1;
    String address;
    Globalclass ob = new Globalclass();
    String addr;
  
    ArrayList<String> holder;
    String totquty;
    String smsorder1;
//    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);
        totqty = findViewById(R.id.txt_totqty);

        cid = findViewById(R.id.txt_c_id);
        cname =findViewById(R.id.txt_c_name);
        caddress = findViewById(R.id.edit_c_address);
        cemail = findViewById(R.id.txt_c_email);
        cphoneno = findViewById(R.id.txt_c_mob);
        totalamt = findViewById(R.id.txt_tot_amt);

        addr = ((Globalclass) getApplication()).c_address;

        cid.setText("Customer Id : "+((Globalclass) getApplication()).c_id);
        cname.setText("Name : "+((Globalclass) getApplication()).c_name);
        caddress.setHint(addr);

        cphoneno.setText("Mobil NO : "+((Globalclass) getApplication()).c_mobil);
        cemail.setText("Email : "+((Globalclass) getApplication()).c_email);
        totqty.setText("Total No Of Product : "+((Globalclass) getApplication()).count);
        phone_no = ((Globalclass) getApplication()).c_mobil;
        int k;
        totamt = 0;

        for (k = 0; k < ((Globalclass) this.getApplication()).count; k++) {
            totamt += Integer.parseInt(((Globalclass) this.getApplication()).amt[k]);
//            totamt += amt;
        }
        totalamt.setText("Total Amount :"+totamt);
//        display();
        totquty = Arrays.toString(((Globalclass) getApplication()).tot_quty);

    }

    public void order1(View view)
    {
        WindowDecorActionBar.TabImpl e1;
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        String url = ob.ip + "ordersave.php";

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        //     Toast.makeText(getBaseContext(),"Run ok"+response+queue.toString(),Toast.LENGTH_LONG).show();
                        String x=response.substring(0,7);
                        if (x.equals("Success"))
                        {

                            sms = response.substring(8)+"\nTotal amount : "+totamt;

                            sendSMS();
                            ((Globalclass) getApplication()).ordernum = orderno;
                            ((Globalclass) getApplication()).count = 0;
                            Intent i = new Intent(Order.this, Dashbord.class);
                            startActivity(i);

//                            Toast.makeText(Order.this, ""+response.substring(8), Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(Order.this, "error", Toast.LENGTH_LONG).show();
                        }
                    }




                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(Order.this, "That didn't work!" + error, Toast.LENGTH_SHORT).show();
            }
        })

                 {

             protected Map<String, String> getParams()
            {
                try {
                    Map<String, String> paramV = new HashMap<>();

                     id =((Globalclass) getApplication()).c_id;
                    JSONArray jino = new JSONArray(((Globalclass)getApplication()).icode);
                    JSONArray jrate = new JSONArray(((Globalclass)getApplication()).irate);
                    JSONArray jqty = new JSONArray(((Globalclass)getApplication()).tot_quty);

                    JSONArray jamt = new JSONArray(((Globalclass)getApplication()).amt);


                    paramV.put("id", String.valueOf(id));
                    paramV.put("totamt", String.valueOf(totamt));
                    if(caddress.getText().toString().length()==0)
                    {
                        paramV.put("addr", String.valueOf(addr));
                    }
                    else{
                        paramV.put("addr",caddress.getText().toString());
                    }

                    paramV.put("jino", jino.toString());
                    paramV.put("jrate", jrate.toString());
                    paramV.put("jqty", jqty.toString());
                    paramV.put("jamt", jamt.toString());

                    return paramV;
//                    pid.setText(cid);

//                    orderid.setText( );
                } catch (JSONException e)
                {
                    Log.e("jsonerror", e.getMessage());
                    return  null;
                }
            }
        };

        int MY_SOCKET_TIMEOUT_MS = 15000; // 15 seconds
        RetryPolicy policy = new DefaultRetryPolicy(
                MY_SOCKET_TIMEOUT_MS,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        );
        stringRequest.setRetryPolicy(policy);
        queue.add(stringRequest);
 }//orrder1 puru save order



    private void sendSMS() {
//        Toast.makeText(Order.this, "ok massege", Toast.LENGTH_SHORT).show();
        String phoneNumber = phone_no;
//         smsorder1= "Thanks for placing an order with No Veggies . You can complete your payment by cash or card once the order is delivered.  If you have any questions, just let us know. ";
            String smsorder2 ="Thanks for placing an order with No Veggies. \nYou can complete your payment by cash or card.\n ";

        String message =smsorder2+sms  ;
        if (checkPermission()) {
//            sendSMS();
        } else
        {
            requestPermission();
        }

        if (phoneNumber.isEmpty() || message.isEmpty())
        {
            return;
        }
        try {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(phoneNumber, null, message, null, null);

            Toast.makeText(this, "Order placed", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Failed to send SMS"+e, Toast.LENGTH_SHORT).show();
            e.printStackTrace();

        }
    }

    private boolean checkPermission()
    {
        return ContextCompat.checkSelfPermission(this, android.Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED;

    }

    private void requestPermission()
    {
        ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.SEND_SMS}, PERMISSION_REQUEST_CODE);

    }
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                sendSMS();
            } else {
                Toast.makeText(this, "Permission denied. Unable to send SMS.", Toast.LENGTH_SHORT).show();
            }
        }

    }
    }