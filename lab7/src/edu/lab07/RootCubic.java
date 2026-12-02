package edu.lab07;

import java.util.Locale;

public class RootCubic extends Root {

    public RootCubic(double number, double precision, boolean logged) {
        super(validateNumber(number), precision, logged);
    }

    private static double validateNumber(double number) {
        if (Math.abs(number) < 1e-300)
            throw new IllegalArgumentException("Number for cubic root must not be zero");
        return number;
    }

    @Override
    public final void setNumber(double number) {
        super.setNumber(validateNumber(number));
    }

    @Override
    public ServiceResult calculate() {
        StringBuilder sb = new StringBuilder().append(String.format(
                Locale.US, "Cubic root of %f, precision %f\n", getNumber(), getPrecision()));

        double start = Math.min(0.0, getNumber());
        double end = Math.max(0.0, getNumber());
        double mid = (start + end) / 2;
        int step = 0;

        while (Math.abs(getNumber() - mid * mid * mid) > getPrecision() && step < MAX_ITERATIONS) {
            if (getNumber() < mid * mid * mid)
                end = mid;
            else
                start = mid;
            mid = (start + end) / 2;
            if (isLogged())
                sb.append(String.format(Locale.US, "- iteration: %-2d, value: %.15f\n", ++step, mid));
            else
                step++;
        }

        if (step >= MAX_ITERATIONS)
            throw new IllegalStateException("Maximum number of iterations exceeded");

        return new ServiceResult(mid, Math.cbrt(getNumber()), sb.toString());
    }
}
