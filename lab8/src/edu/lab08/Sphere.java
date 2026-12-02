package edu.lab08;

public class Sphere extends Ball {
    public Sphere(int mass, int diameter) { super(mass, diameter); }

    @Override
    public double calculateMoment() { return 1. / 6 * getMass() * sqr(getDiameter()); }
}
