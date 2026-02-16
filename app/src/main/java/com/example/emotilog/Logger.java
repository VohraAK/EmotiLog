package com.example.emotilog;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

// the Logger class keeps track of the logged emotions from the main screen.
// it stores an instance of itself in a static variable.
// it stores a list of emotion-events.
// methods: getters, adding-to-list, getting-frequency-map, getting-log-list

public class Logger {
    private static Logger instance;  // holds the one and only copy of the Logger instance, static as it belongs to the class itself
    private final List<EmotionEvent> logs;  // immutable list of logged emotion-events

    // constructor (private)
    private Logger() {
        logs = new ArrayList<>();
    }

    // synchronized for thread-safety (lock)
    public static synchronized Logger getInstance() {

        // get / create instance of Logger
        if (instance == null) {
            instance = new Logger();
        }

        return instance;
    }

    // add a logged emotion to the list
    public void addLog(String emotion) {
        logs.add(new EmotionEvent(emotion));
    }


    // get the list of emotions
    public List<EmotionEvent> getLogs() {
        // Return a copy of the list to prevent external modification (Encapsulation)
        return new ArrayList<>(logs);
    }

    // this function returns a count frequency dict for all emotions in the logs list
    public Map<String, Integer> getEmotionFrequency() {
        Map<String, Integer> frequencyMap = new HashMap<>();

        // iterating over all logs
        for (EmotionEvent event : logs) {
            String emotionName = event.getEmotionName();
            Integer currentCount = frequencyMap.get(emotionName);

            if (currentCount == null) {
                // first time?
                frequencyMap.put(emotionName, 1);
            } else {
                // increment count
                frequencyMap.put(emotionName, currentCount + 1);
            }

        }
        return frequencyMap;
    }
}