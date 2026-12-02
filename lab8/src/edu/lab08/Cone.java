package edu.lab08;

import java.util.List;

public class Cone extends AbstractSolid {
    private int validateRadius(int radius) {
        if (radius <= 0) throw new IllegalArgumentException("Promień musi być dodatni!");
        if (radius > 1000) throw new IllegalArgumentException("Promień nie może być większy niż 1000!");
        return radius;
    }
    public final int getRadius() { return params.get("Promień"); }
    public final void setRadius(int radius) {
        params.put("Promień", validateRadius(radius));
    }

    public Cone(int mass, int radius) {
        super(mass);
        setRadius(radius);
    }

    @Override
    public void setParams(List<String> names, List<Integer> values) {
        validateRadius(values.get(names.indexOf("Promień")));
        super.setParams(names, values);
    }

    @Override
    public double calculateMoment() { return 3. / 10 * getMass() * sqr(getRadius()); }
}
