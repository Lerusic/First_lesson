package org.example.hw8;

public class ReverseWords {
    public static String reverseWords(String a) {
        String[] words = a.split(" ");
        int j = 0;
        String[] cWords = words.clone();
        for (int i = words.length - 1; i >= 0; i--) {
            words[j] = cWords[i];
            j++;
        }
        String results = String.join(" ", words);
        return results;
    }
}

