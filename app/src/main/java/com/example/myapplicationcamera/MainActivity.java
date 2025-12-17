package com.example.myapplicationcamera;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button bc,be;
    private EditText n,a;
private Bitmap imageBit;
    private EditText name, adress;
    private Spinner spinner;
    private RadioButton male, female;
    ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Bundle extras = result.getData().getExtras();
                    imageBit = (Bitmap) extras.get("data");
                }
            }
    );
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        be= findViewById(R.id.button);
        bc = findViewById(R.id.button2);
        male = findViewById(R.id.radioButton3);
        female = findViewById(R.id.radioButton2);
        name = findViewById(R.id.nam);
        adress = findViewById(R.id.add);
        spinner = findViewById(R.id.spinner);

        // Spinner values
        String[] values = {"14", "15", "16", "17"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                values
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        bc.setOnClickListener(v -> {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraLauncher.launch(intent);
        });
        be.setOnClickListener(v -> {

            // Get values from inputs
            String userName = name.getText().toString();
            String userAddress = adress.getText().toString();
            String userAge = spinner.getSelectedItem().toString();
            String gender = male.isChecked() ? "Male" : "Female";

            // Create intent and send data
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("name", userName);
            intent.putExtra("address", userAddress);
            intent.putExtra("age", userAge);
            intent.putExtra("gender", gender);
            if (imageBit != null) {
                intent.putExtra("image", imageBit);
            }

            startActivity(intent);

        });


    }
}

