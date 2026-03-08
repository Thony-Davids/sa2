package com.example.shoppingapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddProductActivity extends AppCompatActivity {
    EditText productNameInput, productPriceInput;
    ImageView productImage;
    Button addProductBtn, selectImageBtn; // Added the select button [cite: 157]
    Uri selectedImageUri; // To store the image path

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        // Initialize views [cite: 162-165]
        productNameInput = findViewById(R.id.productNameInput);
        productPriceInput = findViewById(R.id.productPriceInput);
        productImage = findViewById(R.id.productImage);
        addProductBtn = findViewById(R.id.addProductBtn);
        selectImageBtn = findViewById(R.id.selectImageBtn);

        // 1. The missing click logic for the image button
        selectImageBtn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            startActivityForResult(intent, 100);
        });
        addProductBtn.setOnClickListener(v -> {
            // 1. Get the data from the EditTexts [cite: 139, 144]
            String name = productNameInput.getText().toString();
            String priceStr = productPriceInput.getText().toString();
            double price = Double.parseDouble(priceStr); // Convert string to number

            // 2. Create an Intent to carry the data back
            Intent resultIntent = new Intent();
            resultIntent.putExtra("name", name);
            resultIntent.putExtra("price", price);

            // Check if an image was selected [cite: 80]
            if (selectedImageUri != null) {
                resultIntent.putExtra("image", selectedImageUri.toString());
            }

            // 3. Set the result and close this screen
            setResult(RESULT_OK, resultIntent);
            finish();
        });

    }

    // 2. The code that catches the image you picked
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && requestCode == 100 && data != null) {
            selectedImageUri = data.getData();
            String uriString = selectedImageUri.toString();
            productImage.setImageURI(selectedImageUri);

            Intent resultIntent = new Intent();
            resultIntent.putExtra("image", uriString);// Shows the image in the UI [cite: 130]
        }
    }
}
