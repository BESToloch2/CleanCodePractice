package gpt;

import java.util.List;
import java.util.Optional;

public class FindFirstA {
    public static String findFirstStartingWithA(List<String> strings){
        return strings.stream().filter(e -> e.startsWith("A")).findFirst().orElse("Not found");

    }

    public static void main(String[] args) {
        System.out.println(findFirstStartingWithA(List.of("John", "Bob", "Alex", "Anna", "Mike")));
        System.out.println(findFirstStartingWithA(List.of("John", "Bob", "Mike")));
        System.out.println(findFirstStartingWithA(List.of()));
    }
}
