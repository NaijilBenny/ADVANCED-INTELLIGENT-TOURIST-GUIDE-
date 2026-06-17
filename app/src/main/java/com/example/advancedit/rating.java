package com.example.advancedit;

import androidx.annotation.NonNull;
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
import android.widget.RatingBar;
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

public class rating extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    EditText e1;
    RatingBar r1;
    Button b1;

    SharedPreferences sh;
    String rating,review;
    ArrayList<String>place_name,place_id;
    String url3;
    String url1,pid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating);
        r1=findViewById(R.id.ratingBar);
        e1=findViewById(R.id.editTextTextPersonName9);
        b1=findViewById(R.id.button9);

        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());

//        url1 ="http://"+sh.getString("ip", "") + ":5000/viewplace";
//        RequestQueue queue = Volley.newRequestQueue(rating.this);
//
//        StringRequest stringRequest = new StringRequest(Request.Method.POST, url1,new Response.Listener<String>() {
//            @Override
//            public void onResponse(String response) {
//                // Display the response string.
//                Log.d("+++++++++++++++++",response);
//                try {
//
//                    JSONArray ar=new JSONArray(response);
//                    place_name= new ArrayList<>();
//                    place_id= new ArrayList<>();
//
//
//                    for(int i=0;i<ar.length();i++)
//                    {
//                        JSONObject jo=ar.getJSONObject(i);
//                        place_name.add(jo.getString("name"));
//                        place_id.add(jo.getString("place_id"));
//
//
//
//                    }
//
//                     ArrayAdapter<String> ad=new ArrayAdapter<>(rating.this,android.R.layout.simple_list_item_1,place_name);
//                    s1.setAdapter(ad);
//
////                    l1.setAdapter(new Custom(viewuser.this,name,place));
//                    s1.setOnItemSelectedListener(rating.this);
//
//                } catch (Exception e) {
//                    Log.d("=========", e.toString());
//                }
//
//
//            }
//
//        }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//
//                Toast.makeText(rating.this, "err"+error, Toast.LENGTH_SHORT).show();
//            }
//        }) {
//            @Override
//            protected Map<String, String> getParams() {
//                Map<String, String> params = new HashMap<>();
//
//                return params;
//            }
//        };
//        queue.add(stringRequest);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pid=getIntent().getStringExtra("pid");
                rating = String.valueOf(r1.getRating());
                review = e1.getText().toString();
                if (rating.equalsIgnoreCase("0.0")) {
                    Toast.makeText(rating.this, "Please Select Yur Rating ", Toast.LENGTH_SHORT).show();
                } else if (review.equalsIgnoreCase("")) {
                    e1.setError("ENTER THE REVIEW");
                } else {


                    RequestQueue queue = Volley.newRequestQueue(rating.this);
                    String url3 = "http://" + sh.getString("ip", "") + ":5000/addrating";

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
                                    Toast.makeText(rating.this, "sended ", Toast.LENGTH_SHORT).show();


                                } else {

                                    Toast.makeText(rating.this, "Invalid ", Toast.LENGTH_SHORT).show();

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
                            params.put("pid", pid);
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
        pid=place_id.get(i);

    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }
}