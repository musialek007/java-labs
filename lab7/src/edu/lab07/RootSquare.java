package edu.lab07;

import java.util.Locale;

public class RootSquare extends Root {

    public RootSquare(double number, double precision, boolean logged) {
        super(validateNumber(number), precision, logged);
    }

    private static double validateNumber(double number) {
        if (number <= 0)
            throw new IllegalArgumentException("Number for square root must be positive");
        return number;
    }

    @Override
    public final void setNumber(double number) {
        super.setNumber(validateNumber(number));
    }

    @Override
    public ServiceResult calculate() {
        StringBuilder sb = new StringBuilder().append(String.format(
                Locale.US, "Square root of %f, precision %f\n", getNumber(), getPrecision()));

        double x = getNumber(); // w PDF: number/2, ale dla 2 daje x=y=1 i pętla się nie wykonuje
        double y = 1.0;
        int step = 0;

        while (Math.abs(x - y) > getPrecision() && step < MAX_ITERATIONS) {
            x = (x + y) / 2;
            y = getNumber() / x;
            if (isLogged())
                sb.append(String.format(Locale.US, "- iteration: %-2d, value: %.15f\n", ++step, x));
            else
                step++;
        }

        if (step >= MAX_ITERATIONS)
            throw new IllegalStateException("Maximum number of iterations exceeded");

        return new ServiceResult(x, Math.sqrt(getNumber()), sb.toString());
    }
}
