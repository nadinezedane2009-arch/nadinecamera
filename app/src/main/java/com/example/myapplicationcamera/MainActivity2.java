package com.example.myapplicationcamera;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    private String name,address,age,gender;
    private ImageView im ;
    private TextView text;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main2);



            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_main2);
            text=findViewById(R.id.textView2);
            im=findViewById(R.id.imageView);
            Intent get = getIntent();
            name= get.getStringExtra("name");
            address= get.getStringExtra("address");
            age= get.getStringExtra("age");
            gender= get.getStringExtra("gender");
            text.setText(
                    "Name: " + name + "\n" +
                            "Address: " + address + "\n" +
                            "Age: " + age + "\n" +
                            "Gender: " + gender
            );
            Bitmap bit = get.getParcelableExtra("image");
            if (bit != null) {
                im.setImageBitmap(bit);
            } else {
                im.setImageResource(R.drawable.ic_launcher_background);
            }


        };
    }

