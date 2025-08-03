package com.v2v.instalogin1;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    String usernameText, passwordText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText usernameET = findViewById(R.id.username);
        EditText passwordET = findViewById(R.id.password);


        Button button = findViewById(R.id.btn);
        button.setOnClickListener((View v)-> {
            usernameText = usernameET.getText().toString();
            passwordText = passwordET.getText().toString();
            if(usernameText.equals("Pranjali") && passwordText.equals("123")) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                Intent i = new Intent(MainActivity.this, secondActivity.class);
                i.putExtra("user" , usernameText);
                startActivity(i);
            }
        });
        TextView signUpText = findViewById(R.id.signUpText);

        SpannableString ss = new SpannableString("Don't have an account? Sign Up");

        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(View textView) {
                Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
                startActivity(intent);
            }

            @Override
            public void updateDrawState(TextPaint ds) {
        super.updateDrawState(ds);
        ds.setColor(Color.parseColor("#3897F0")); // Instagram-style blue
        ds.setUnderlineText(false); // Optional: no underline
    }
};

        ss.setSpan(clickableSpan, 23, 30, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        signUpText.setText(ss);
        signUpText.setMovementMethod(LinkMovementMethod.getInstance());
        signUpText.setHighlightColor(Color.TRANSPARENT);

    }
}
