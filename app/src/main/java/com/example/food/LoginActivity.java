package com.example.food;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class LoginActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("Welcome Back!");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(230, 75, 45));

        EditText email = new EditText(this);
        email.setHint("Enter Email");

        EditText password = new EditText(this);
        password.setHint("Enter Password");
        password.setInputType(129);

        Button login = new Button(this);
        login.setText("LOGIN");

        Button signup = new Button(this);
        signup.setText("Create New Account");

        layout.addView(title);
        layout.addView(email);
        layout.addView(password);
        layout.addView(login);
        layout.addView(signup);

        setContentView(layout);

        login.setOnClickListener(v -> {
            if (email.getText().toString().trim().isEmpty()
                    || password.getText().toString().trim().isEmpty()) {
                Toast.makeText(this, "Enter email and password",
                        Toast.LENGTH_SHORT).show();
            } else {
                startActivity(new Intent(
                        LoginActivity.this, MainActivity.class
                ));
                finish();
            }
        });

        signup.setOnClickListener(v -> {
            startActivity(new Intent(
                    LoginActivity.this, SignupActivity.class
            ));
        });
    }
}