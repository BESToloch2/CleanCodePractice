package practice2;

public class Dry {

    public static int addition(int... operands) {
        int sum = 0;
        for (int operanda : operands) {
            sum += operanda;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(addition(1, 2, 3, 4));
        System.out.println(addition(1, 2));
        System.out.println(addition(2));
        System.out.println(addition());
    }
}

class MathOperations {
    public int add(int a, int b) {
        return a + b;
    }

    public int addThreeNumbers(int a, int b, int c) {
        return a + b + c;
    }

    public int addFourNumbers(int a, int b, int c, int d) {
        return a + b + c + d;
    }
}