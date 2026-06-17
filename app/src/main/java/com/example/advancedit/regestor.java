package com.example.advancedit;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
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

public class regestor extends AppCompatActivity {
    EditText e1,e2,e3,e4,e5,e6,e7,e8,e9,e10;
    Button b1;
    SharedPreferences sh;
    String fname,lname,place,post,pin,email,phone,uname,password;


    @SuppressLint("CutPasteId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_regestor);
        e1=findViewById(R.id.editTextTextPersonName20);
        e2=findViewById(R.id.editTextTextPersonName22);
        e3=findViewById(R.id.editTextTextPersonName2);
        e4=findViewById(R.id.editTextTextPersonName5);
        e5=findViewById(R.id.editTextTextPersonName7);
        e6=findViewById(R.id.editTextTextPersonName8);
        e7=findViewById(R.id.editTextTextPersonName10);
        e8=findViewById(R.id.editTextTextPersonName11);
        e9=findViewById(R.id.editTextTextPersonName12);
        e10=findViewById(R.id.editTextTextPersonName12);
        b1=findViewById(R.id.button5);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fname = e1.getText().toString();
                lname = e2.getText().toString();
                place = e3.getText().toString();
                post = e4.getText().toString();
                pin = e5.getText().toString();
                email = e6.getText().toString();
                phone = e7.getText().toString();
                uname = e8.getText().toString();
                password = e9.getText().toString();


                if(fname.equalsIgnoreCase(""))
                {
                    e1.setError("ENTER FIRSTNAME");
                }
                else if(!fname.matches("^[a-zA-Z]*$"))
                {
                    e1.setError("characters allowed");
                }
                else if (lname.equalsIgnoreCase(""))
                {
                    e2.setError("ENTER LASTNAME");
                }
                else if(!lname.matches("^[a-zA-Z]*$"))
                {
                    e2.setError("characters allowed");
                }
                else if (place.equalsIgnoreCase(""))
                {
                    e4.setError("ENTER PLACE");
                }

                else if (post.equalsIgnoreCase(""))
                {
                    e5.setError("ENTER POST");
                }

                else if (pin.equalsIgnoreCase(""))
                {
                    e6.setError("ENTER PIN");
                }
                else if(pin.length()!=6)
                {
                    e6.setError("invalid pin");
                    e6.requestFocus();


                }
                else if (email.equalsIgnoreCase(""))
                {
//                    e7.setError("ENTER EMAIL");
//                }
//                else if(!Patterns.EMAIL_ADDRESS.matcher(email).matches())
//                {
//                    e7.setError("Enter Valid Email");
//                    e7.requestFocus();
                }
                else if (phone.equalsIgnoreCase(""))
                {
                    e8.setError("ENTER PHONE");
                }
                else if(phone.length()<10)
                {
                    e8.setError("Minimum 10 nos required");
                    e8.requestFocus();


                }

                else if (uname.equalsIgnoreCase(""))
                {
                    e9.setError("ENTER USERNAME");
                }
                else if (password.equalsIgnoreCase(""))
                {
                    e10.setError("ENTER PASSWORD");
                }


                else {


                    // Instantiate the RequestQueue.
                    RequestQueue queue = Volley.newRequestQueue(regestor.this);
                    String url = "http://" + sh.getString("ip", "") + ":5000/register";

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
//                                String lid = json.getString("id");
//                                SharedPreferences.Editor edp = sh.edit();
//                                edp.putString("lid", lid);
//                                edp.commit();
                                Intent ik = new Intent(getApplicationContext(), login.class);
                                startActivity(ik);

                            } else {

                                Toast.makeText(regestor.this, "Invalid ", Toast.LENGTH_SHORT).show();

                            }
                            } catch (JSONException e) {
                                Toast.makeText(getApplicationContext(), "exp"+e, Toast.LENGTH_LONG).show();

                                e.printStackTrace();
                            }


                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {

                            Toast.makeText(getApplicationContext(), "Error"+error, Toast.LENGTH_LONG).show();
                        }
                    }) {
                        @Override
                        protected Map<String, String> getParams() {
                            Map<String, String> params = new HashMap<String, String>();
                            params.put("Fname", fname);
                            params.put("Lname", lname);
                            params.put("place", place);
                            params.put("post", post);
                            params.put("pin", pin);
                            params.put("email", email);
                            params.put("phone", phone);
                            params.put("uname", uname);
                            params.put("psw", password);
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
        Intent i=new Intent(getApplicationContext(),login.class);
        startActivity(i);


        super.onBackPressed();
    }

}