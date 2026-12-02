package edu.lab07;

public abstract class Root {
    protected static final int MAX_ITERATIONS = 1000;

    private double number;
    private double precision;
    private boolean logged;

    public Root(double number, double precision, boolean logged) {
        this.number = validateNumber(number);
        setPrecision(precision);
        setLogged(logged);
    }

    private static double validateNumber(double number) {
        if (!Double.isFinite(number))
            throw new IllegalArgumentException("Number must be finite");
        return number;
    }

    public abstract ServiceResult calculate();

    public double getNumber() {
        return number;
    }

    public void setNumber(double number) {
        this.number = validateNumber(number);
    }

    public double getPrecision() {
        return precision;
    }

    public final void setPrecision(double precision) {
        if (precision <= 0)
            throw new IllegalArgumentException("Precision must be positive");
        this.precision = precision;
    }

    public boolean isLogged() {
        return logged;
    }

    public final void setLogged(boolean logged) {
        this.logged = logged;
    }
}
