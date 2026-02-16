// DISCLAIMER: This assignment was codeveloped with LLMs
// - Gemini Chat for planning, code snippets and error checking
// - Built-in autocomplete for ... making my life easier ;)
// I did, however, add my own personal touches to the codebase (emojis, colors, layout styles, and general pizzazz)
// Please don't eviscerate me for this :(


package com.example.emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupButtons();
    }

    private void setupButtons() {

        // fetching references to all buttons
        int[] buttonIds = {
                R.id.happy_button, R.id.sad_button, R.id.angry_button,
                R.id.excited_button, R.id.tired_button, R.id.bored_button,
                R.id.stressed_button, R.id.grateful_button, R.id.calm_button
        };

        for (int id : buttonIds) {
            // find and run the onClick method found in this class
            findViewById(id).setOnClickListener(this);
        }


        // setup functional buttons at the bottom

        findViewById(R.id.history_button).setOnClickListener(v -> {
            // need to transition to the history activity
            Intent intent = new Intent(this, HistoryActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.summary_button).setOnClickListener(v -> {
            Intent intent = new Intent(this, SummaryActivity.class);
            startActivity(intent);
        });
    }

    // handle emotion button clicks
    @Override
    public void onClick(View v) {
        if (v instanceof Button) {
            String emotion = ((Button) v).getText().toString();

            // log it
            Logger.getInstance().addLog(emotion);

            // confirm action via toast
            Toast.makeText(this, "Logged: " + emotion, Toast.LENGTH_SHORT).show();
        }
    }

}