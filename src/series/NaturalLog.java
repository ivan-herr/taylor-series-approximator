package series;

public class NaturalLog extends TaylorSeries {
    public NaturalLog(double x, int numTerms) {
        super(x, numTerms);
    }

    public static void verifyXValue(double x) {
        if (x <= -1 || x > 1) {
            throw new IllegalArgumentException("x must be in (-1, 1] for ln(1+x) to converge");
        }
    }

    // Uses the identity ln(1+x) = 2 * Σ (y^(2n+1)) / (2n+1), where y = x/(x+2)
    // Converges significantly faster than the standard series, especially near x = 1
    public static double calculateNaturalLog(double x, int numTerms) {
        double y = x / (x + 2);
        double power = y;
        double result = 0;

        for (int n = 0; n < numTerms; n++) {
            result += power / (2*n + 1);

            if (Math.abs(power / (2*n + 1)) < 1e-12) break;

            power *= y * y;
        }

        return 2 * result;
    }
}
