package edu.lab08;

import java.util.List;

public class Ball extends AbstractSolid {
    private int validateDiameter(int diameter) {
        if (diameter <= 0) throw new IllegalArgumentException("Średnica musi być dodatnia!");
        if (diameter > 1000) throw new IllegalArgumentException("Średnica nie może być większa niż 1000!");
        return diameter;
    }
    public final int getDiameter() { return params.get("Średnica"); }
    public final void setDiameter(int diameter) {
        params.put("Średnica", validateDiameter(diameter));
    }

    public Ball(int mass, int diameter) {
        super(mass);
        setDiameter(diameter);
    }

    @Override
    public void setParams(List<String> names, List<Integer> values) {
        validateDiameter(values.get(names.indexOf("Średnica")));
        super.setParams(names, values);
    }

    @Override
    public double calculateMoment() { return 1. / 10 * getMass() * sqr(getDiameter()); }
}
