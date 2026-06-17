package com.example.advancedit;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class send_feedback extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    EditText e1;
    Spinner s1;
    Button b1;
    String feedback,url;
    SharedPreferences sh;
    ArrayList<String>hid,hos;
    String url1,hhid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_feedback);
        e1 = findViewById(R.id.editTextTextPersonName6);
        s1 = findViewById(R.id.spinner2);
        b1 = findViewById(R.id.button7);
        sh = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        url1 ="http://"+sh.getString("ip", "") + ":5000/hospitalty";
        RequestQueue queue = Volley.newRequestQueue(send_feedback.this);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url1,new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                // Display the response string.
                Log.d("+++++++++++++++++",response);
                try {

                    JSONArray ar=new JSONArray(response);
                    hid= new ArrayList<>();
                    hos= new ArrayList<>();
//                    place= new ArrayList<>();
//                    gender=new ArrayList<>();
//                    photo=new ArrayList<>();

                    for(int i=0;i<ar.length();i++)
                    {
                        JSONObject jo=ar.getJSONObject(i);
                        hid.add(jo.getString("hl_id"));
                        hos.add(jo.getString("name"));
//                        place.add(jo.getString("place"));
//                        gender.add(jo.getString("gender"));
//                        photo.add(jo.getString("photo"));
//

                    }

                     ArrayAdapter<String> ad=new ArrayAdapter<>(send_feedback.this,android.R.layout.simple_list_item_1,hos);
                    s1.setAdapter(ad);

//                    l1.setAdapter(new Custom(viewuser.this,name,place));
                    s1.setOnItemSelectedListener(send_feedback.this);

                } catch (Exception e) {
                    Log.d("=========", e.toString());
                }


            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Toast.makeText(send_feedback.this, "err"+error, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();

                return params;
            }
        };
        queue.add(stringRequest);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                feedback = e1.getText().toString();
                if (feedback.equalsIgnoreCase("")) {
                    e1.setError("ENTER THE FEEDBACK");
                } else {


                    // Instantiate the RequestQueue.
                    RequestQueue queue = Volley.newRequestQueue(send_feedback.this);
                    String url = "http://" + sh.getString("ip", "") + ":5000/sendfeedback";

                    // Request a string response from the provided URL.
                    StringRequest stringRequest = new StringRequest(Request.Method.POST, url, new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            // Display the response string.
                            Log.d("+++++++++++++++++", response);
                            try {
                                JSONObject json = new JSONObject(response);
                                String res = json.getString("task");
                                if (res.equalsIgnoreCase("error")) {
                                    Toast.makeText(getApplicationContext(), res, Toast.LENGTH_LONG).show();
                                } else {
                                    startActivity(new Intent(getApplicationContext(), user_home.class));
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {

                            Toast.makeText(getApplicationContext(), "Error" + error, Toast.LENGTH_LONG).show();
                        }
                    }) {
                        @Override
                        protected Map<String, String> getParams() {
                            Map<String, String> params = new HashMap<String, String>();
                            params.put("feed", feedback);
                            params.put("lid", sh.getString("lid", ""));
                            params.put("hid", hhid);


                            return params;
                        }
                    };
                    // Add the request to the RequestQueue.
                    queue.add(stringRequest);

                }
            }


        });
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        hhid=hid.get(position);

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
    @Override
    public void onBackPressed() {
        Intent i=new Intent(getApplicationContext(),user_home.class);
        startActivity(i);


        super.onBackPressed();
    }
}