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

            double inFeet = value * source.getFactor();   // to base
            return inFeet / target.getFactor();           // to target
        }

        public QuantityLength convertTo(LengthUnit target) {
            double result = convert(this.value, this.unit, target);
            return new QuantityLength(result, target);
        }

        // -------- UC6: ADDITION --------
        public static QuantityLength add(QuantityLength l1, QuantityLength l2) {
            if (l1 == null || l2 == null) {
                throw new IllegalArgumentException("Operands cannot be null");
            }

            // Convert both to FEET
            double v1 = l1.value * l1.unit.getFactor();
            double v2 = l2.value * l2.unit.getFactor();

            // Add
            double sumFeet = v1 + v2;

            // Convert back to unit of first operand
            double result = sumFeet / l1.unit.getFactor();

            return new QuantityLength(result, l1.unit);
        }

        // equals override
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

    // -------- MAIN --------
    public static void main(String[] args) {

        // UC5 Conversion
        System.out.println("Conversion:");
        System.out.println("1 FEET -> INCHES = " +
                QuantityLength.convert(1.0, LengthUnit.FEET, LengthUnit.INCHES));

        // UC6 Addition
        System.out.println("\nAddition:");

        QuantityLength l1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12, LengthUnit.INCHES);

        QuantityLength result = QuantityLength.add(l1, l2);

        System.out.println(l1 + " + " + l2 + " = " + result);

        // Equality check
        System.out.println("\nEquality:");
        System.out.println("Are equal? " + l1.equals(l2));
    }
}