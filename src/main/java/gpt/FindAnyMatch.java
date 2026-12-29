package gpt;

import java.util.List;

public class FindAnyMatch {
    public static void main(String[] args) {

        System.out.println(hasLongWord(List.of("Java", "Spring", "Programming", "Test")));

        System.out.println(hasLongWord(List.of("Java", "Spring", "Code", "Test")));

        System.out.println(hasLongWord(List.of()));
    }

    private static boolean hasLongWord(List<String> strings) {
        return strings.stream().anyMatch(e -> e.length() > 10);
    }
}

