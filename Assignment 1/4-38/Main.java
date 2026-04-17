import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // problem a
        System.out.print("Enter a positive number above 0: ");
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        while (n <= 0) {
            n = scanner.nextInt();
        }
        Factorial factorial = new Factorial();
        System.out.printf("the factorial of %d is %d \n", n, factorial.CalculateFactorial(n));

        System.out.print("enter a number, the higher the more accurate");
        n = scanner.nextInt();
        EstimatedE estimatede = new EstimatedE();
        System.out.printf("estimated e: %f \n", estimatede.estimatedE(n));

        System.out.println("Enter an x for e^x: ");
        int x = scanner.nextInt();
        System.out.println("Enter a number, the higher the more accurate: ");
        n = scanner.nextInt();
        CalculateEX calculateex = new CalculateEX();
        System.out.printf("e^%d = %f", n, calculateex.calculateEX(x, n));
        
        scanner.close();
    }
    
}