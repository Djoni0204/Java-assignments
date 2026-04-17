public class EstimatedE extends Factorial {
    public float estimatedE(int n) {
        float sum = 1;
        for (int i = 1; i < n; i++) {
            sum = sum + (float) 1 / CalculateFactorial(i);
        }
        return sum;
    }
}
