package com.example.food;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import java.util.ArrayList;

public class CartActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 30, 25, 25);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("My Shopping Cart 🛒");
        title.setTextSize(27);
        title.setTextColor(Color.rgb(230, 75, 45));

        layout.addView(title);

        ArrayList<String> items =
                getIntent().getStringArrayListExtra("cartItems");

        if (items == null || items.isEmpty()) {

            TextView empty = new TextView(this);
            empty.setText("Your cart is empty!");
            empty.setTextSize(20);
            layout.addView(empty);

        } else {

            for (String item : items) {
                TextView food = new TextView(this);
                food.setText("• " + item);
                food.setTextSize(19);
                food.setPadding(5, 12, 5, 12);
                food.setTextColor(Color.BLACK);
                layout.addView(food);
            }
        }

        Button checkout = new Button(this);
        checkout.setText("PLACE ORDER");

        layout.addView(checkout);

        setContentView(layout);

        checkout.setOnClickListener(v -> {

            if (items == null || items.isEmpty()) {
                Toast.makeText(this, "Your cart is empty!",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Order placed successfully!",
                        Toast.LENGTH_LONG).show();

                finish();
            }
        });
    }
}