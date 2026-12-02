package edu.lab07;

public class ServiceResult {
    private final double value;
    private final double libValue;
    private final String log;

    public ServiceResult(double value, double libValue, String log) {
        this.value = value;
        this.libValue = libValue;
        this.log = log;
    }

    public double getValue() {
        return value;
    }

    public double getLibValue() {
        return libValue;
    }

    public String getLog() {
        return log;
    }
}