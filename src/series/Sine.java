package series;

public class Sine extends TaylorSeries {

    public Sine(double x, int numTerms) {
        super(x, numTerms);
    }

    public static double calculateSine(double x, int numTerms) {
        x = x % (2 * Math.PI);
        double result = x;
        double currentTerm = x;

        for (int n= 1; n <= numTerms; n++) {
            double denominator = (2*n + 1) * (2*n);

            currentTerm *= (-x * x) / denominator;

            result += currentTerm;

            if (Math.abs(currentTerm) < 1e-12) break;
        }
        return result;
    }
}
