package gpt;

public class FindSecondLarge {

    private static Integer returnSecondLarge(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int large = numbers[0];
        Integer secondLarge = null;
        //10, 5, 10, 8
        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > large) {
                secondLarge = large;
                large = numbers[i];
            } else if (numbers[i] < large && (secondLarge == null || numbers[i] > secondLarge)) {
                secondLarge = numbers[i];
            }
        }
        return secondLarge;
    }

    public static void main(String[] args) {
        System.out.println(returnSecondLarge(new int[]{3, 7, 2, 9, 5}));
        System.out.println(returnSecondLarge(new int[]{10, 10, 8, 5}));
        System.out.println(returnSecondLarge(new int[]{-5, -2, -10, -3}));
        System.out.println(returnSecondLarge(new int[]{4, 4, 4}));
        System.out.println(returnSecondLarge(new int[]{7}));
    }
}
