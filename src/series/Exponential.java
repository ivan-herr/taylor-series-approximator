package series;

public class Exponential extends TaylorSeries {

    public Exponential(double x, int numTerms) {
        super(x, numTerms);
    }

    public static double calculateExponential(double x, int numTerms) {
        double result = 1;
        double currentTerm = 1;

        for (int n = 1; n <= numTerms; n++) {
            currentTerm *= x / n;
            result += currentTerm;

            if (Math.abs(currentTerm) < 1e-12) break;
        }
        return result;
    }
}
