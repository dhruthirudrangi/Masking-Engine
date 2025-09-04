package com.example.myapplication;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.List;
import com.example.myapplication.R;

import com.example.myapplication.BoundingBox;
import com.example.myapplication.MaskingEngine;

public class MainActivity extends AppCompatActivity {

    private ImageView imageView; // Declare as private field

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);  // Make sure your layout has an ImageView with id=imageView

        imageView = findViewById(R.id.imageView);  // Link the ImageView from your layout

        // Load a sample bitmap for testing (change to your image resource)
        Bitmap originalBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.test_image); // The filename you used when downloading/generated the image

        // Example/dummy bounding boxes for blackout
        List<BoundingBox> dummyBoxes = Arrays.asList(
                new BoundingBox(0, 0, 500, 500, "face"),
                new BoundingBox(500, 500, 1500, 800, "OTP")
        );

        // Apply the blackout masking
        Bitmap maskedBitmap = MaskingEngine.maskSensitiveAreasWithBlackout(originalBitmap, dummyBoxes);

        // Show result in your app
        imageView.setImageBitmap(maskedBitmap);
    }
}
