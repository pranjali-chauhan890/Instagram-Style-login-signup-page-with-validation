

package com.v2v.instalogin1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    EditText emailInput, fullNameInput, usernameInput, passwordInput;
    Button signUpBtn;
    TextView loginLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        // Binding UI elements
        emailInput = findViewById(R.id.email);
        fullNameInput = findViewById(R.id.fullname);
        usernameInput = findViewById(R.id.username);
        passwordInput = findViewById(R.id.password);
        signUpBtn = findViewById(R.id.signupButton);
        loginLink = findViewById(R.id.loginLink);

        // Sign Up button click
        signUpBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String emailText = emailInput.getText().toString().trim();
                String nameText = fullNameInput.getText().toString().trim();
                String usernameText = usernameInput.getText().toString().trim();
                String passwordText = passwordInput.getText().toString().trim();

                // Field validations
                if (emailText.isEmpty()) {
                    Toast.makeText(ThirdActivity.this, "Please enter email", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (nameText.isEmpty()) {
                    Toast.makeText(ThirdActivity.this, "Please enter full name", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (usernameText.isEmpty()) {
                    Toast.makeText(ThirdActivity.this, "Please enter username", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (passwordText.isEmpty()) {
                    Toast.makeText(ThirdActivity.this, "Please enter password", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Success message and move to Welcome screen
                Toast.makeText(ThirdActivity.this, "Sign Up Successful", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(ThirdActivity.this, FourthActivity.class);
                intent.putExtra("username", usernameText);
                startActivity(intent);
            }
        });

        // Login link to go back to login screen
        if (loginLink != null) {
            loginLink.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ThirdActivity.this, MainActivity.class);
                    startActivity(intent);
                }
            });
        } else {
            Toast.makeText(ThirdActivity.this, "Login link not found", Toast.LENGTH_SHORT).show();
        }
    }
}