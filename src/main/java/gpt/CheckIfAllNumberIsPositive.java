package gpt;

import java.util.List;

public class CheckIfAllNumberIsPositive {

    private static boolean isAllPositive(List<Integer> numbers) {

        if (numbers == null || numbers.isEmpty()) throw new IllegalArgumentException("List can not be null or empty");

        return numbers.stream()
                .allMatch(e -> e > 0);
    }

    public static void main(String[] args) {
        System.out.println(isAllPositive(List.of(1, 5, 8, 12)));
        System.out.println(isAllPositive(List.of(1, -5, 8, 12)));
        System.out.println(isAllPositive(List.of(1, 0, 8, 12)));
        System.out.println(isAllPositive(List.of()));
    }
}
