package Lab4tasks;

public class task7 {
// a) minimum
    public static int min(int a, int b) {
        if (a < b)
            return a;
        else
            return b;
    }
// b) maximum
    public static int max(int a, int b) {
        if (a > b)
            return a;
        else
            return b;
    }
// c) sum of array elements
    public static int sum(int[] args) {
        int total = 0;

        for (int num : args) {
            total += num;
        }

        return total;
    }
// d) mean (average)
    public static float mean(int[] args) {
        if (args.length == 0)
            return 0;

        return (float) sum(args) / args.length;
    }
// e) factorial
    public static int factorial(int n) {
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }
//testing
    public static void main(String[] args) {

        int[] numbers = {2, 4, 6, 8};

        System.out.println("Min: " + min(3, 7));
        System.out.println("Max: " + max(3, 7));
        System.out.println("Sum: " + sum(numbers));
        System.out.println("Mean: " + mean(numbers));
        System.out.println("Factorial: " + factorial(5));
    }
}