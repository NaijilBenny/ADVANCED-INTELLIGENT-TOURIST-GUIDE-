package com.example.advancedit;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class hospitality extends AppCompatActivity implements AdapterView.OnItemClickListener {
    ListView l1;
    SharedPreferences sh;
    ArrayList<String> Name,Address,Phone,Email,hid;
    String url,hhid;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospitality);
        l1=findViewById(R.id.list2);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());




        url ="http://"+sh.getString("ip", "") + ":5000/nearest_hospitality";
        RequestQueue queue = Volley.newRequestQueue(hospitality.this);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                // Display the response string.
                Log.d("+++++++++++++++++",response);
                try {

                    JSONArray ar=new JSONArray(response);
                    hid= new ArrayList<>();
                    Name= new ArrayList<>();
                    Address= new ArrayList<>();
                    Phone= new ArrayList<>();
                    Email=new ArrayList<>();

                    for(int i=0;i<ar.length();i++)
                    {
                        JSONObject jo=ar.getJSONObject(i);
                        hid.add(jo.getString("hl_id"));
                        Name.add(jo.getString("name"));
                        Address.add(jo.getString("place")+jo.getString("post")+jo.getString("pin"));
                        Phone.add(jo.getString("contact"));
                        Email.add(jo.getString("email"));



                    }

                    // ArrayAdapter<String> ad=new ArrayAdapter<>(Home.this,android.R.layout.simple_list_item_1,name);
                    //lv.setAdapter(ad);

                    l1.setAdapter(new custom4(hospitality.this,Name,Address,Phone,Email));
                    l1.setOnItemClickListener(hospitality.this);

                } catch (Exception e) {
                    Log.d("=========", e.toString());
                }


            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Toast.makeText(hospitality.this, "err"+error, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("lati",LocationService.lati);
                params.put("longi",LocationService.logi);
                params.put("lid",sh.getString("lid",""));

                return params;
            }
        };
        queue.add(stringRequest);
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        hhid=hid.get(position);

        Intent i=new Intent(getApplicationContext(),view_rooms_for_booking.class);
        i.putExtra("hid",hhid );
        startActivity(i);

    }
    @Override
    public void onBackPressed() {
        Intent i=new Intent(getApplicationContext(),user_home.class);
        startActivity(i);


        super.onBackPressed();
    }

}