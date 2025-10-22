package com.example.mathexercise;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    private Button ch1, chall,bet1020,to10;
    private TextView tv1,tv2,tv3,tvX,tvY;
    private EditText edA;
    private int countg=0,countb=0,fcount=0,scount=0,x=0,y=0,num1,num2,num3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ch1=findViewById(R.id.check);
        chall=findViewById(R.id.challenge);
        bet1020=findViewById(R.id.betwe1020);
        to10=findViewById(R.id.unt10);
        tv1=findViewById(R.id.tv1);
        tv2=findViewById(R.id.tv2);
        tv3=findViewById(R.id.tv3);
        tvX=findViewById(R.id.tvX);
        tvY=findViewById(R.id.tvY);
        edA=findViewById(R.id.edA);
        tv1.setText(countb+"bad");
        tv3.setText(countg+"good");
        to10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                x = (int) (Math.random() * 11);
                y= (int) (Math.random() * 11);
                tvX.setText(x+"");
                tvY.setText(y+"");

            }
        });
        bet1020.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                x = (int) (Math.random() * 11+10);
                y= (int) (Math.random() * 11+10);
                tvX.setText(x+"");
                tvY.setText(y+"");
            }
        });
        chall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                x = (int) (Math.random() * 81+20);
                y= (int) (Math.random() * 81+20);
                tvX.setText(x+"");
                tvY.setText(y+"");
            }
        });
        ch1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1=Integer.parseInt(tvX.getText().toString());
                num2=Integer.parseInt(tvY.getText().toString());
                num3=Integer.parseInt(edA.getText().toString());
                if (num2<=10){
                    if(num3==num1*num2){
                        countg++;
                        fcount++;
                        tv3.setText(countg+"good");
                    }
                    else{
                        fcount=0;
                        countb++;
                        tv1.setText(countb+"bad");
                    }
                }
                if (num2>10&&num2<20){
                    if(num3==num1*num2){
                        countg++;
                        scount++;
                        tv3.setText(countg+"good");
                    }
                    else{
                        scount=0;
                        countb++;
                        tv1.setText(countb+"bad");
                    }
                }
                if (num2>20){
                    if(num3==num1*num2){
                        countg++;
                        tv3.setText(countg+"good");

                    }
                    else{
                        countb++;
                        tv1.setText(countb+"bad");
                    }
                }
                }

        });



    }
}