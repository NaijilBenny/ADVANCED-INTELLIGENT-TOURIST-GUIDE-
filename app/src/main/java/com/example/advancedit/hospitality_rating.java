package com.example.advancedit;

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
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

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

public class hospitality_rating extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    EditText e1;
    RatingBar r1;
    Button b1;
    Spinner s1;
    SharedPreferences sh;
    String rating,review;
    ArrayList<String>hid,hos;
    String url1,hhid;
    String url3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospitality_rating);
        r1=findViewById(R.id.ratingBar);
        e1=findViewById(R.id.editTextTextPersonName9);
        b1=findViewById(R.id.button9);
        s1=findViewById(R.id.spinner);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());

        url1 ="http://"+sh.getString("ip", "") + ":5000/hospitalty";
        RequestQueue queue = Volley.newRequestQueue(hospitality_rating.this);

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

                    ArrayAdapter<String> ad=new ArrayAdapter<>(hospitality_rating.this,android.R.layout.simple_list_item_1,hos);
                    s1.setAdapter(ad);

//                    l1.setAdapter(new Custom(viewuser.this,name,place));
                    s1.setOnItemSelectedListener(hospitality_rating.this);

                } catch (Exception e) {
                    Log.d("=========", e.toString());
                }


            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Toast.makeText(hospitality_rating.this, "err"+error, Toast.LENGTH_SHORT).show();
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

                rating = String.valueOf(r1.getRating());
                review = e1.getText().toString();
                if (rating.equalsIgnoreCase("0.0")) {
                    Toast.makeText(hospitality_rating.this, "Please Select Yur Rating ", Toast.LENGTH_SHORT).show();

                } else if (review.equalsIgnoreCase("")) {
                    e1.setError("ENTER review");
                } else {


                    RequestQueue queue = Volley.newRequestQueue(hospitality_rating.this);
                    String url3 = "http://" + sh.getString("ip", "") + ":5000/addrating_h";

                    // Request a string response from the provided URL.
                    StringRequest stringRequest = new StringRequest(Request.Method.POST, url3, new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            // Display the response string.
                            Log.d("+++++++++++++++++", response);
                            try {
                                JSONObject json = new JSONObject(response);
                                String res = json.getString("task");

                                if (res.equalsIgnoreCase("valid")) {
//                                String lid = json.getString("id");
//                                SharedPreferences.Editor edp = sh.edit();
//                                edp.putString("lid", lid);
//                                edp.commit();
                                    Intent ik = new Intent(getApplicationContext(), user_home.class);
                                    startActivity(ik);
                                    Toast.makeText(hospitality_rating.this, "sended ", Toast.LENGTH_SHORT).show();


                                } else {

                                    Toast.makeText(hospitality_rating.this, "Invalid ", Toast.LENGTH_SHORT).show();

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
                            params.put("rating", rating);
                            params.put("review", review);
                            params.put("hid", hhid);
                            params.put("uid", sh.getString("lid", ""));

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
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        hhid=hid.get(i);

    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }
    @Override
    public void onBackPressed() {
        Intent i=new Intent(getApplicationContext(),user_home.class);
        startActivity(i);


        super.onBackPressed();
    }

}