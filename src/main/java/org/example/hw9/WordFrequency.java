package org.example.hw9;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;


public class WordFrequency {

    public static Map<String, Integer> countWords(String text) {
        Map<String, Integer> frequency = new HashMap<>();
        String punctuation = text.replaceAll("\\p{Punct}", "");
        String key = punctuation.trim().toLowerCase();
        String[] words = key.split("\\s+");
        for (String word : words) {
            if (word.isEmpty()) continue;
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }
        return frequency;
    }
}

