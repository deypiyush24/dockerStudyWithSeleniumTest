package Pages.Questions;

public class Fibonacci {
    public static void main(String[] args) {
        int count = 10; // Number of terms to display
        int first = 0;
        int second = 1;

        System.out.print("Fibonacci Series: ");

        for (int i = 1; i <= count; i++) {
            System.out.print(first + " ");

            // Calculate next term
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
