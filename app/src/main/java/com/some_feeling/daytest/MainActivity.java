package com.some_feeling.daytest;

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

    EditText edtext;
    Button button;
    TextView tvdisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtext = findViewById(R.id.edtext);
        button = findViewById(R.id.button);
        tvdisplay = findViewById(R.id.tvdisplay);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                String mystring = edtext.getText().toString();

                if (mystring.isEmpty()){
                    edtext.setError("please enter a number");
                } else {

                    int myint = Integer.parseInt(mystring);

                    if (myint >= 1 && myint <= 7){

                        edtext.setError(null);

                        if (myint == 1) {
                            tvdisplay.setText("Sunday");
                        } else if (myint == 2) {
                            tvdisplay.setText("Monday");
                        } else if (myint == 3) {
                            tvdisplay.setText("Tuesday");
                        } else if (myint == 4) {
                            tvdisplay.setText("Wednesday");
                        } else if (myint == 5) {
                            tvdisplay.setText("Thursday");
                        } else if (myint == 6) {
                            tvdisplay.setText("Friday");
                        } else if (myint == 7) {
                            tvdisplay.setText("Saturday");
                        }
                    } else {
                        tvdisplay.setText("");
                        edtext.setError("Plz Enter 1 to 7 number");
                    }
                }

            }
        });

    }
}