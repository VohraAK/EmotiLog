package com.example.emotilog;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        // create a mapping from emojis to names
        Map<String, String> emotionMap = new HashMap<>();

        emotionMap.put("😊", "😊 Happy");
        emotionMap.put("😔", "😔 Sad");
        emotionMap.put("😡", "😡 Angry");
        emotionMap.put("🥳", "🥳 Excited");
        emotionMap.put("🥱", "🥱 Tired");
        emotionMap.put("🫩", "🫩 Bored");
        emotionMap.put("😰", "😰 Stressed");
        emotionMap.put("😇", "😇 Grateful");
       emotionMap.put("😌", "😌 Calm");

        // get the listview for the summary data
        ListView listView = findViewById(R.id.summary_list);

        // get emotion frequency from Logger obj
        Map<String, Integer> frequencyMap = Logger.getInstance().getEmotionFrequency();

        // summary formatting!!!
        List<String> displayList = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {

            // get mapping from emotionMap
            String emotionName = emotionMap.get(entry.getKey());
            displayList.add(emotionMap.get(entry.getKey()) + " : " + entry.getValue() + " times");
        }

        // binding to UI (ew)
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayList
        );

        listView.setAdapter(adapter);

        // back FAB !!!!
        findViewById(R.id.summary_back_fab).setOnClickListener(v -> finish());

    }
}