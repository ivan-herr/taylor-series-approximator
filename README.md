# Taylor Series Approximator ∑

A Java implementation of Taylor series approximations for four common mathematical functions, built as a numerical analysis exercise.

## 📋 Functions Implemented

| Function | Class | Built-in Comparison |
|----------|-------|-------------------|
| sin(x) | `Sine` | `Math.sin(x)` |
| cos(x) | `Cosine` | `Math.cos(x)` |
| eˣ | `Exponential` | `Math.exp(x)` |
| ln(1+x) | `NaturalLog` | `Math.log(1+x)` |

## ⚙️ Design Decisions

- **Incremental term updates** — each term is derived from the previous one by a single multiply, avoiding redundant factorial and power recalculations.
- **Early exit** — the series stops once a term falls below 1e-12, since for alternating series the error is bounded by the first neglected term.
- **Range reduction** — sin and cos map x into [0, 2π) before applying the series to avoid catastrophic cancellation for large x.
- **Alternative ln series** — uses the identity ln(1+x) = 2 * Σ (y^(2n+1)) / (2n+1) where y = x/(x+2), which converges much faster than the standard series near x = 1.

## 💻 Sample Output

![img.png](img.png)

## 📝 Notes

All approximations achieve errors in the 1e-13 to 1e-15 range for typical inputs,
which is at the limit of IEEE 754 double precision arithmetic.