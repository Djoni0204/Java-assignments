public class CalculateEX extends Factorial{
    public float calculateEX(int x, int n) {
        float sum = 1.0f;
        for (int i = 1; i <= n; i++) {
            sum = sum + (float) exponential(x, i) / CalculateFactorial(i);
        }
        return sum;
    }

    public int exponential(int a, int b) {
        if (b == 0) {
            return 1;
        }

        int sum = 1;
        for (int i = b; i >= 1; i--) {
            sum = sum * a;
        }
        return sum;
    }
}
