package gpt;

import java.util.HashMap;
import java.util.Map;

public class AnagramWithHashMap {

    private static boolean isAnagram(String string1, String string2) {
        if (string1 == null || string2 == null || string1.isBlank() || string2.isBlank()) {
            throw new IllegalArgumentException("Strings can not be null");
        }

        if (string1.length() != string2.length()) {
            return false;
        }

        Map<Character, Integer> charFrequency = new HashMap<>();

        for (int i = 0; i < string1.length(); i++) {
           char currentCharacter = string1.charAt(i);
           charFrequency.put()
        }

    }
}
