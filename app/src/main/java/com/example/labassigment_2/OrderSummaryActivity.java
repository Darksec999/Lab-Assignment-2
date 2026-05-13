package com.example.labassigment_2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_order_summary);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        TextView tvOrderDetails = findViewById(R.id.tvOrderDetails);


        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String name = extras.getString("name", "N/A");
            String phone = extras.getString("phone", "N/A");
            String email = extras.getString("email", "N/A");
            String food = extras.getString("food", "N/A");


            String formattedSummary =
                    "Name: " + name + "\n" +
                            "Phone: " + phone + "\n" +
                            "Email: " + email + "\n" +
                            "Item: " + food;

            tvOrderDetails.setText(formattedSummary);
        }
    }
}