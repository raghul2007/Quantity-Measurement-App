public class QuantityMeasurementApp {

    // ENUM
    enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084);

        private final double factor;

        LengthUnit(double factor) {
            this.factor = factor;
        }

        public double getFactor() {
            return factor;
        }
    }

    // CLASS
    static class QuantityLength {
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

        // -------- UC5: CONVERSION --------
        public static double convert(double value, LengthUnit source, LengthUnit target) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }
            if (source == null || target == null) {
                throw new IllegalArgumentException("Units cannot be null");
            }

            double inFeet = value * source.getFactor();
            return inFeet / target.getFactor();
        }

        public QuantityLength convertTo(LengthUnit target) {
            return new QuantityLength(convert(this.value, this.unit, target), target);
        }

        // -------- UC6: ADDITION (default → first unit) --------
        public static QuantityLength add(QuantityLength l1, QuantityLength l2) {
            return add(l1, l2, l1.unit); // reuse UC7 logic
        }

        // -------- UC7: ADDITION WITH TARGET UNIT --------
        public static QuantityLength add(QuantityLength l1, QuantityLength l2, LengthUnit target) {
            if (l1 == null || l2 == null || target == null) {
                throw new IllegalArgumentException("Invalid input");
            }

            // Convert both to base (FEET)
            double v1 = l1.value * l1.unit.getFactor();
            double v2 = l2.value * l2.unit.getFactor();

            double sumFeet = v1 + v2;

            // Convert to target unit
            double result = sumFeet / target.getFactor();

            return new QuantityLength(result, target);
        }

        // equals
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof QuantityLength)) return false;

            QuantityLength other = (QuantityLength) obj;

            double v1 = this.value * this.unit.getFactor();
            double v2 = other.value * other.unit.getFactor();

            return Math.abs(v1 - v2) < 1e-6;
        }

        // toString
        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // MAIN
    public static void main(String[] args) {

        // UC5 Conversion
        System.out.println("Conversion:");
        System.out.println("1 FEET → INCHES = " +
                QuantityLength.convert(1, LengthUnit.FEET, LengthUnit.INCHES));

        // UC6 Addition
        System.out.println("\nAddition (default unit):");
        QuantityLength l1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12, LengthUnit.INCHES);

        System.out.println(l1 + " + " + l2 + " = " +
                QuantityLength.add(l1, l2));

        // UC7 Addition with target unit
        System.out.println("\nAddition (target unit):");
        System.out.println("Result in INCHES: " +
                QuantityLength.add(l1, l2, LengthUnit.INCHES));

        System.out.println("Result in YARDS: " +
                QuantityLength.add(l1, l2, LengthUnit.YARDS));

        // Equality
        System.out.println("\nEquality:");
        System.out.println("Are equal? " + l1.equals(l2));
    }
}