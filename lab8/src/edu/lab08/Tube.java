package edu.lab08;

import java.util.List;

public class Tube extends Cylinder {
    private int validateInnerRadius(int innerRadius, int radius) {
        if (innerRadius <= 0)
            throw new IllegalArgumentException("Promień wewnętrzny musi być dodatni!");
        if (innerRadius > 1000)
            throw new IllegalArgumentException("Promień wewnętrzny nie może być większy niż 1000!");
        if (innerRadius >= radius)
            throw new IllegalArgumentException("Promień wewnętrzny musi być mniejszy niż zewnętrzny!");
        return innerRadius;
    }
    public final int getInnerRadius() { return params.get("Promień wewn."); }
    public final void setInnerRadius(int innerRadius) {
        this.params.put("Promień wewn.", validateInnerRadius(innerRadius, getRadius()));
    }

    public Tube(int mass, int radius, int innerRadius) {
        super(mass, radius);
        setInnerRadius(innerRadius);
    }

    @Override
    public void setParams(List<String> names, List<Integer> values) {
        validateInnerRadius(values.get(names.indexOf("Promień wewn.")),
                            values.get(names.indexOf("Promień")));
        super.setParams(names, values);
    }

    @Override
    public double calculateMoment() {
        return 1. / 2 * getMass() * (sqr(getRadius()) + sqr(getInnerRadius()));
    }
}
