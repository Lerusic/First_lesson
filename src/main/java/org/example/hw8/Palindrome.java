package org.example.hw8;

public class Palindrome {
    public static boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String[] words = s.split("");
        int j = 0;
        String[] cWords = words.clone();
        for (int i = words.length - 1; i >= 0; i--) {
            words[j] = cWords[i];
            j++;
            ;
        }
        String results = String.join("", words);
        return results.equals(s);
    }
}




