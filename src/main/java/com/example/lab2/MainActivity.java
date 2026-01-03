package com.example.lab2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    //for the numbers to pop up in the view box
    Random random = new Random();
    TextView firstNum;
    TextView secondNum;
    TextView outcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        onInt();
    }

    public void onInt(){
        firstNum = findViewById(R.id.editFirstNum);
        secondNum = findViewById(R.id.editSecoundNum);
        outcome = findViewById(R.id.output);
    }

    //public void calculator(){



    //}


    public void onClick(View v){

    }




















    public void onClick() {
        //numbers 1-20
        int randomNum = random.nextInt(21);
       return randomNum;
    }

}










