import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    
        System.out.println("Please enter 2 numbers: ");
        // Get 2 numbers to compare
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();

        scanner.close(); // close the scanner so it doens't leak

        Comparer comparer = new Comparer(); // making a new object

        System.out.println(comparer.compareNumbers(num1, num2));
    }
}