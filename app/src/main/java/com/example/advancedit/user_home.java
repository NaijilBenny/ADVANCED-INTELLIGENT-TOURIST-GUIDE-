package com.example.advancedit;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;

public class user_home extends AppCompatActivity {
    Button b1;
    Button b2;
    Button b3;
    Button b4;
    Button b5,b6,b7,b8,b9;
    SharedPreferences sh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_home);
        b1 = findViewById(R.id.button8);
        b2 = findViewById(R.id.button10);
        b3 = findViewById(R.id.button11);
        b4 = findViewById(R.id.button12);
        b5 = findViewById(R.id.button14);
        b6 = findViewById(R.id.button18);
        b7 = findViewById(R.id.button19);
        b8 = findViewById(R.id.button20);
        b9 = findViewById(R.id.button21);
        b6.setVisibility(View.GONE);



        sh = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ik = new Intent(getApplicationContext(), searchplace.class);
                startActivity(ik);



            }
        });
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ik = new Intent(getApplicationContext(), add_place.class);
                startActivity(ik);



            }
        });
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ik = new Intent(getApplicationContext(), send_feedback.class);
                startActivity(ik);



            }
        });
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ik = new Intent(getApplicationContext(),view_complant.class);
                startActivity(ik);



            }
        });

        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ik = new Intent(getApplicationContext(), rating.class);
                startActivity(ik);




            }
        });

        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ik = new Intent(getApplicationContext(),hospitality_rating.class);
                startActivity(ik);




            }
        });
        b8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ik = new Intent(getApplicationContext(),hospitality.class);
                startActivity(ik);




            }
        });
        b9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ik = new Intent(getApplicationContext(),view_booking_status.class);
                startActivity(ik);




            }
        });


        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ik = new Intent(getApplicationContext(), login.class);
                startActivity(ik);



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