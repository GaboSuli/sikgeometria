package com.example.sikgeometria;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        EditText szog1 = findViewById(R.id.szog1);
        EditText szog2 = findViewById(R.id.szog2);
        EditText aOldal = findViewById(R.id.aOldal);
        EditText bOldal = findViewById(R.id.bOldal);
        EditText cOldal = findViewById(R.id.cOldal);
        TextView szogText = findViewById(R.id.szog3Label);
        TextView teruletText = findViewById(R.id.teruletLabel);
        Button szogSzamolas = findViewById(R.id.szogSzamolas);
        Button teruletSzamolas = findViewById(R.id.teruletSzamolas);
        teruletSzamolas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double a = Double.parseDouble(aOldal.getText().toString());
                    double b = Double.parseDouble(bOldal.getText().toString());
                    double c = Double.parseDouble(cOldal.getText().toString());
                    if (a <= 0 || b <= 0 || c <= 0)
                        throw new Exception("Nem lehet egyik oldal se 0 vagy kisebb.");
                    if (!(a+b > c) || !(b+c>a) || !(a+c>b))
                        throw new Exception("Nem lehet az egyik 2 oldal összege kissebb mint a 3.");
                    double s = (a+b+c)/2;
                    double terulet = Math.sqrt(s*(s-a)*(s-b)*(s-c));
                    teruletText.setText("A terület: " + terulet);
                }
                catch (Exception e)
                {
                    teruletText.setText("Hiba történt: "+e.getMessage());
                }
            }
        });
        szogSzamolas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double szog1Szam = Double.parseDouble(szog1.getText().toString());
                    double szog2Szam = Double.parseDouble(szog2.getText().toString());
                    if (szog1Szam+szog2Szam >= 180)
                        throw new Exception("A két szög összege nem lehet egyenlö vagy nagyobb mint 180.");
                    double szog3szam = 180-szog1Szam-szog2Szam;
                    szogText.setText("A harmadik szög: "+szog3szam);
                }
                catch (Exception e)
                {
                    szogText.setText("Hiba történt: "+e.getMessage());
                }
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}