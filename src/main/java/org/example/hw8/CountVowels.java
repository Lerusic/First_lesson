package org.example.hw8;

public class CountVowels {

    public static int countVowels(String s) {
        int vowels = 0;
        for (int i = 0; i <= s.length() - 1; i++)
            switch (s.toLowerCase().charAt(i)) {
                case 'a', 'e','i','o','u'->vowels += 1;
            }
        return vowels;
    }

}
