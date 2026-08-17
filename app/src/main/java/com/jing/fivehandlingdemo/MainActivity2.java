package com.jing.fivehandlingdemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

    public class MainActivity2 extends AppCompatActivity {
        final String FILE_NAME = "test.txt";

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_main2);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        public void readLine(View view)  {
            FileInputStream fis;
            try {
                fis = openFileInput(FILE_NAME);
                Toast.makeText(getApplicationContext(),
                        "File open SUccessfully",
                        Toast.LENGTH_LONG).show();
                BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
                String str =  reader.readLine();
                Toast.makeText(getApplicationContext(),
                        "Line 1 "+ str,
                        Toast.LENGTH_LONG).show();

            } catch (FileNotFoundException e) {
                Toast.makeText(getApplicationContext(),
                        "Error: Unable to File open",
                        Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                Toast.makeText(getApplicationContext(),
                        "Error: Unable to read line",
                        Toast.LENGTH_LONG).show();;
            }
        }

        public void readFile(View view) {
            FileInputStream fis;
            try {
                fis = openFileInput(FILE_NAME);
                Toast.makeText(getApplicationContext(),
                        "File open SUccessfully",
                        Toast.LENGTH_LONG).show();
                BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
                String str ="";
                String line ="";
                while( (line =   reader.readLine())!= null)  {
                    str += line+"\n";
                }

                Toast.makeText(getApplicationContext(),
                        "File "+ str,
                        Toast.LENGTH_LONG).show();

            } catch (FileNotFoundException e) {
                Toast.makeText(getApplicationContext(),
                        "Error: Unable to File open",
                        Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                Toast.makeText(getApplicationContext(),
                        "Error: Unable to read file",
                        Toast.LENGTH_LONG).show();;
            }
        }

        public void wrtieFile(View view) {
            FileOutputStream fos;

            try {
                fos = openFileOutput(FILE_NAME, MODE_PRIVATE);
                String str = "Welcome to File Handling \n\r";
                fos.write(str.getBytes());
                Toast.makeText(getApplicationContext(),
                        "File added Successfully with" + str,
                        Toast.LENGTH_LONG).show();
                fos.close();
            } catch (FileNotFoundException e) {
                Toast.makeText(getApplicationContext(),
                        "Error: Unable to File open",
                        Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                Toast.makeText(getApplicationContext(),
                        "Error: Unable to write to File",
                        Toast.LENGTH_LONG).show();;
            }
        }

        public void addToFile(View view) {
            FileOutputStream fos;

            try {
                fos = openFileOutput(FILE_NAME, MODE_PRIVATE|MODE_APPEND);
                String str = "This is just another line\n\r";
                fos.write(str.getBytes());
                Toast.makeText(getApplicationContext(),
                        "File added Successfully with" + str,
                        Toast.LENGTH_LONG).show();
                fos.close();
            } catch (FileNotFoundException e) {
                Toast.makeText(getApplicationContext(),
                        "Error: Unable to File open",
                        Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                Toast.makeText(getApplicationContext(),
                        "Error: Unable to write to File",
                        Toast.LENGTH_LONG).show();;
            }
        }
    }