package dev.recursion;

public class Power {
    public static double powerOf(double x, int n) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return powerOf(1 / x, -(n + 1)) / x;
        }
        return x * powerOf(x, n - 1);
    }

    public static double powerOfSquare(double x, int n) {
        if(n == 0) {
            return 1;
        } else if (n < 0) {
            return powerOfSquare(1 / x, -(n + 1)) / x;
        } else {
            double partial = powerOfSquare(x, n / 2);
            double result = partial * partial;

            if(n % 2 == 1) {
                result *= x;
            }

            return result;
        }
    }
}
