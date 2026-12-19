package com.example.food;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends Activity {

    ArrayList<String> cartItems = new ArrayList<>();

    LinearLayout layout;

    private void addFood(String name, String price) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(15, 15, 15, 15);
        card.setBackgroundColor(Color.rgb(255, 240, 230));

        TextView food = new TextView(this);
        food.setText(name + "   " + price);
        food.setTextSize(19);
        food.setTextColor(Color.BLACK);

        Button add = new Button(this);
        add.setText("ADD TO CART");

        add.setOnClickListener(v -> {
            cartItems.add(name + " - " + price);
            Toast.makeText(this, name + " added to cart",
                    Toast.LENGTH_SHORT).show();
        });

        card.addView(food);
        card.addView(add);

        layout.addView(card);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("Foodie 🍔");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(230, 75, 45));

        TextView welcome = new TextView(this);
        welcome.setText("What would you like to eat?");
        welcome.setTextSize(19);
        welcome.setTextColor(Color.BLACK);

        Button cart = new Button(this);
        cart.setText("🛒 View My Cart");

        layout.addView(title);
        layout.addView(welcome);

        addFood("🍔 Burger", "Rs. 450");
        addFood("🍕 Pizza", "Rs. 900");
        addFood("🍟 French Fries", "Rs. 250");
        addFood("🥪 Sandwich", "Rs. 350");
        addFood("🍗 Fried Chicken", "Rs. 550");
        addFood("🥤 Cold Drink", "Rs. 150");

        layout.addView(cart);

        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(layout);

        setContentView(scrollView);

        cart.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this, CartActivity.class
            );

            intent.putStringArrayListExtra("cartItems", cartItems);

            startActivity(intent);
        });
    }
}