package com.example.advancedit;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class book_room extends AppCompatActivity {
    EditText e1,e2;
    Button b1;
    String Date,number_of_days;
    SharedPreferences sh;
    String url;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_room);
        e1=findViewById(R.id.editTextTextPersonName13);
        e2=findViewById(R.id.editTextTextPersonName14);
        b1=findViewById(R.id.button13);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Date = e1.getText().toString();
                number_of_days = e2.getText().toString();
                if (Date.equalsIgnoreCase("")) {
                    e1.setError("ENTER The Date");
                } else if (number_of_days.equalsIgnoreCase("")) {
                    e2.setError("ENTER the number_of_days");
                } else {

                    RequestQueue queue = Volley.newRequestQueue(book_room.this);
                    url = "http://" + sh.getString("ip", "") + ":5000/bookroom";

                    // Request a string response from the provided URL.
                    StringRequest stringRequest = new StringRequest(Request.Method.POST, url, new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            // Display the response string.
                            Log.d("+++++++++++++++++", response);
                            try {
                                JSONObject json = new JSONObject(response);
                                String res = json.getString("task");

                                if (res.equalsIgnoreCase("valid")) {

                                    Intent ik = new Intent(getApplicationContext(), hospitality.class);
                                    startActivity(ik);
                                    Toast.makeText(book_room.this, "Booked ", Toast.LENGTH_SHORT).show();


                                } else {

                                    Toast.makeText(book_room.this, "Invalid ", Toast.LENGTH_SHORT).show();

                                }
                            } catch (JSONException e) {
                                Toast.makeText(getApplicationContext(), "exp" + e, Toast.LENGTH_LONG).show();
                                e.printStackTrace();
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {

                            Toast.makeText(getApplicationContext(), "Error" + error, Toast.LENGTH_LONG).show();
                        }
                    }) {
                        @NonNull
                        @Override
                        protected Map<String, String> getParams() {
                            Map<String, String> params = new HashMap<String, String>();
                            params.put("rid", getIntent().getStringExtra("rid"));
                            params.put("uid", sh.getString("lid", ""));
                            params.put("date", Date);
                            params.put("no_of_days", number_of_days);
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
    public void onBackPressed() {
        Intent i=new Intent(getApplicationContext(),hospitality.class);
        startActivity(i);


        super.onBackPressed();
    }
}