package lab2;

public abstract class Circuit {
    public abstract double getResistance();
    public abstract double getPotentialDiff();
    public abstract void applyPotentialDiff(double v);

    // P = V × I
    
    public double getPower() {
        return getPotentialDiff() * getCurrent();
    }

    
    // I = V / R (Ohm's)
    public double getCurrent() {
        return getPotentialDiff() / getResistance();
    }
}