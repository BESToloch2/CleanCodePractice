package gpt;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class AnagramWithHashMap {

    private static boolean isAnagram(String string1, String string2) {
        if (string1 == null || string2 == null || string1.isBlank() || string2.isBlank()) {
            throw new IllegalArgumentException("Strings can not be null");
        }

        if (string1.length() != string2.length()) {
            return false;
        }

        string1 = string1.toLowerCase(Locale.ROOT);
        string2 = string2.toLowerCase(Locale.ROOT);

        Map<Character, Integer> charFrequency = new HashMap<>();

        for (int i = 0; i < string1.length(); i++) {
            char currentCharacter = string1.charAt(i);
            charFrequency.put(currentCharacter, charFrequency.getOrDefault(currentCharacter, 0) + 1);
        }

        for (int i = 0; i < string2.length(); i++) {
            char currentCharacter = string2.charAt(i);
            if (!charFrequency.containsKey(currentCharacter)) {
                return false;
            }

            charFrequency.put(currentCharacter, charFrequency.get(currentCharacter) - 1);

            if (charFrequency.get(currentCharacter) == 0) {
                charFrequency.remove(currentCharacter);
            }
        }
        return charFrequency.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent")); //t
        System.out.println(isAnagram("earth", "heart")); //t
        System.out.println(isAnagram("hello", "world")); //f
        System.out.println(isAnagram("aabb", "abab")); //t
        System.out.println(isAnagram("aabb", "abbb")); //f
        System.out.println(isAnagram("abc", "abcd")); //f
    }
}
