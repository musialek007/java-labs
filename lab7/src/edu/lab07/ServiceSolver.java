package edu.lab07;

public class ServiceSolver {

    public ServiceResult calculate(RootType type, double number,
                                   double precision, boolean logged) {

        Root root = switch (type) {
            case SQUARE -> new RootSquare(number, precision, logged);
            case CUBIC -> new RootCubic(number, precision, logged);
        };
        return root.calculate();
    }
}
