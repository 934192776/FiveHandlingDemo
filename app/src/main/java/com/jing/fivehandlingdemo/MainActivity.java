package com.jing.fivehandlingdemo;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    static final String SHARED_PREF = "PrefDemo";
    SharedPreferences sharedPref;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        sharedPref = getSharedPreferences(SHARED_PREF,MODE_PRIVATE);
        editor = sharedPref.edit();
    }

    public void writePref(View view) {
        editor.putString("MSG", "Welcome to shared Pref Demo");
        editor.putInt("HIGH_SCORE", 150);
        editor.putBoolean("DARK", true);
        editor.apply();
    }

    public void readPref(View view) {
        String msg = sharedPref.getString("MSG", "------");
        int score = sharedPref.getInt("HIGH_SCORE", 0);
        boolean dark = sharedPref.getBoolean("DARK", false);
        Toast.makeText(getApplicationContext(),
                msg +" :\n"+score+ " : \n"+ dark,
                Toast.LENGTH_LONG).show();
    }

    public void clearPref(View view) {
        editor.clear();
        editor.apply();
        Toast.makeText(getApplicationContext(),
                "All Preferences Cleared",
                Toast.LENGTH_LONG).show();
    }
}