package series;

public class Cosine extends TaylorSeries {

    public Cosine(double x, int numTerms) {
        super(x, numTerms);
    }

    public static double calculateCosine(double x, int numTerms) {
        x = x % (2 * Math.PI);
        double result = 1;
        double currentTerm = 1;

        for (int n= 1; n <= numTerms; n++) {
            double denominator = (2*n) * (2*n - 1);

            currentTerm *= (-x * x) / denominator;

            result += currentTerm;

            if (Math.abs(currentTerm) < 1e-12) break;
        }
        return result;
    }
}
