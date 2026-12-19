package com.example.food;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class SignupActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("Create Account");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(230, 75, 45));

        EditText name = new EditText(this);
        name.setHint("Full Name");

        EditText email = new EditText(this);
        email.setHint("Email Address");
        email.setInputType(33);

        EditText password = new EditText(this);
        password.setHint("Password");
        password.setInputType(129);

        Button register = new Button(this);
        register.setText("SIGN UP");

        layout.addView(title);
        layout.addView(name);
        layout.addView(email);
        layout.addView(password);
        layout.addView(register);

        setContentView(layout);

        register.setOnClickListener(v -> {

            if (name.getText().toString().trim().isEmpty()
                    || email.getText().toString().trim().isEmpty()
                    || password.getText().toString().trim().isEmpty()) {

                Toast.makeText(this, "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this, "Account created!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        SignupActivity.this, MainActivity.class
                );

                startActivity(intent);
                finish();
            }
        });
    }
}