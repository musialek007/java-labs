package edu.lab08;

import java.util.HashMap;
import java.util.List;

public abstract class AbstractSolid {
    protected HashMap<String, Integer> params = new HashMap<>();

    public AbstractSolid(int mass) {
        setMass(mass);
    }

    private int validateMass(int mass) {
        if (mass <= 0) throw new IllegalArgumentException("Masa musi być dodatnia!");
        if (mass > 1000) throw new IllegalArgumentException("Masa nie może być większa niż 1000!");
        return mass;
    }

    public final int getMass() { return this.params.get("Masa"); }
    public final void setMass(int mass) { this.params.put("Masa", validateMass(mass)); }

    public void setParams(List<String> names, List<Integer> values) {
        validateMass(values.get(names.indexOf("Masa")));
        this.params.clear();
        for (int i = 0; i < names.size(); i++) this.params.put(names.get(i), values.get(i));
    }

    protected static int sqr(int x) { return Math.multiplyExact(x, x); }

    public abstract double calculateMoment();
}
