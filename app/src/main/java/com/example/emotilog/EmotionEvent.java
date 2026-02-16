package com.example.emotilog;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

// the EmotionEvent class represents the log / event of a pression emoticon
// I did not create an abstract class for Emotion then extending it for each emotion, as I though it was too wasteful
// 9 emotions are plenty for a user to express themselves (almost) fully, so I don't think increasing the number of emoticons would be a good idea
// Plus, it was way simpler to have only 2 classes (EmotionEvent and Logger)

// The class contains as attributes: emotion-name (emoji), and a timestamp
// methods: simple constructors, name-getter, and formatted-time-converter
public class EmotionEvent implements Serializable {
    private String emotionName;
    private final long timestamp; // making this immutable for safety

    // constructor
    public EmotionEvent(String emotionName) {
        this.emotionName = emotionName;
        this.timestamp = System.currentTimeMillis();
    }

    // getter
    public String getEmotionName() { return emotionName; }

    public String getFormattedTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }
}
