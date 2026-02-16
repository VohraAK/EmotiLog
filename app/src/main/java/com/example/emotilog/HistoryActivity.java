package com.example.emotilog;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        ListView listView = findViewById(R.id.history_list);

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


        // get logs from the logger
        List<EmotionEvent> logs = Logger.getInstance().getLogs();

        // convert emotions to strings
        List<String> displayList = new ArrayList<>();
        for (EmotionEvent event : logs) {
            displayList.add(emotionMap.get(event.getEmotionName()) + " | " + event.getFormattedTime());
        }

        // create an adapter to bind data to listview
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayList
        );
        listView.setAdapter(adapter);

        // FAB logic
        findViewById(R.id.fab_back).setOnClickListener(v -> finish());
    }

}