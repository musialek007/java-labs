package edu.lab08;

import java.util.List;

public class Cuboid extends AbstractSolid {
    private int validateLength(int length) {
        if (length <= 0) throw new IllegalArgumentException("Długość musi być dodatnia!");
        if (length > 1000) throw new IllegalArgumentException("Długość nie może być większa niż 1000!");
        return length;
    }
    private int validateWidth(int width) {
        if (width <= 0) throw new IllegalArgumentException("Szerokość musi być dodatnia!");
        if (width > 1000) throw new IllegalArgumentException("Szerokość nie może być większa niż 1000!");
        return width;
    }
    public final int getLength() { return params.get("Długość"); }
    public final void setLength(int length) { params.put("Długość", validateLength(length)); }
    public final int getWidth() { return params.get("Szerokość"); }
    public final void setWidth(int width) { params.put("Szerokość", validateWidth(width)); }

    public Cuboid(int mass, int length, int width) {
        super(mass);
        setLength(length);
        setWidth(width);
    }

    @Override
    public void setParams(List<String> names, List<Integer> values) {
        validateLength(values.get(names.indexOf("Długość")));
        validateWidth(values.get(names.indexOf("Szerokość")));
        super.setParams(names, values);
    }

    @Override
    public double calculateMoment() {
        return 1. / 12 * getMass() * (sqr(getLength()) + sqr(getWidth()));
    }
}
