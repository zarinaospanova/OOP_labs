package lab2;

public class Series extends Circuit {
    private Circuit first;
    private Circuit second;
    private double potentialDifference;

    public Series(Circuit first, Circuit second) {
        this.first = first;
        this.second = second;
        this.potentialDifference = 0.0;
    }
    
    // R = R1 + R2

    @Override
    public double getResistance() {
        return first.getResistance() + second.getResistance();
    }

    @Override
    public double getPotentialDiff() {
        return potentialDifference;
    }

    @Override
    public void applyPotentialDiff(double v) {
        this.potentialDifference = v;

        double totalResistance = getResistance();
        double current = v / totalResistance;

        
        // V = I × R
        
        double v1 = current * first.getResistance();
        double v2 = current * second.getResistance();

        first.applyPotentialDiff(v1);
        second.applyPotentialDiff(v2);
    }

    @Override
    public String toString() {
        return "Series{R=" + getResistance() + ", V=" + potentialDifference + "}";
    }
}