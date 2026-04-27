// -------- Standalone Enum (UC8) --------
enum LengthUnit {
    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(0.0328084);

    private final double factor; // relative to FEET

    LengthUnit(double factor) {
        this.factor = factor;
    }

    // Convert to base unit (FEET)
    public double toBase(double value) {
        return value * factor;
    }

    // Convert from base unit (FEET)
    public double fromBase(double baseValue) {
        return baseValue / factor;
    }
}

// -------- Quantity Class --------
class QuantityLength {
    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid value");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    // UC5 Conversion
    public QuantityLength convertTo(LengthUnit target) {
        double base = unit.toBase(value);
        double result = target.fromBase(base);
        return new QuantityLength(result, target);
    }

    // UC6 + UC7 Addition
    public QuantityLength add(QuantityLength other, LengthUnit target) {
        if (other == null || target == null) {
            throw new IllegalArgumentException("Invalid input");
        }

        double base1 = this.unit.toBase(this.value);
        double base2 = other.unit.toBase(other.value);

        double sum = base1 + base2;

        double result = target.fromBase(sum);

        return new QuantityLength(result, target);
    }

    // equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof QuantityLength)) return false;

        QuantityLength other = (QuantityLength) obj;

        double v1 = this.unit.toBase(this.value);
        double v2 = other.unit.toBase(other.value);

        return Math.abs(v1 - v2) < 1e-6;
    }

    // toString
    @Override
    public String toString() {
        return value + " " + unit;
    }
}

// -------- MAIN CLASS --------
public class QuantityMeasurementApp {
    public static void main(String[] args) {

        QuantityLength l1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12, LengthUnit.INCHES);

        // Conversion
        System.out.println("Convert:");
        System.out.println(l1 + " -> " + l1.convertTo(LengthUnit.INCHES));

        // Addition with target unit
        System.out.println("\nAddition:");
        System.out.println(l1 + " + " + l2 + " = " +
                l1.add(l2, LengthUnit.FEET));

        System.out.println("In INCHES: " +
                l1.add(l2, LengthUnit.INCHES));

        System.out.println("In YARDS: " +
                l1.add(l2, LengthUnit.YARDS));

        // Equality
        System.out.println("\nEquality:");
        System.out.println(l1 + " == " + l2 + " ? " + l1.equals(l2));
    }
}