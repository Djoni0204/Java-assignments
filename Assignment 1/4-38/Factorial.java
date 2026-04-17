public class Factorial {
    public int CalculateFactorial(int n) {
        int sum = n;
        for (int i = n - 1; i >= 1; i--) {
            sum = sum * i;
        }
        return sum;
    }
}
