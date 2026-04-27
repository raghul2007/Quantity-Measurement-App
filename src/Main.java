public class QuantityMeasurementApp {

    // ENUM for units
    enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084); // 1 cm in feet

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    // QuantityLength Class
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

        // Static conversion method
        public static double convert(double value, LengthUnit source, LengthUnit target) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }
            if (source == null || target == null) {
                throw new IllegalArgumentException("Units cannot be null");
            }

            // Convert to base unit (FEET)
            double valueInFeet = value * source.getConversionFactor();

            // Convert to target unit
            return valueInFeet / target.getConversionFactor();
        }

        // Instance method
        public QuantityLength convertTo(LengthUnit target) {
            double convertedValue = convert(this.value, this.unit, target);
            return new QuantityLength(convertedValue, target);
        }

        // equals override
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof QuantityLength)) return false;

            QuantityLength other = (QuantityLength) obj;

            double thisInFeet = this.value * this.unit.getConversionFactor();
            double otherInFeet = other.value * other.unit.getConversionFactor();

            return Math.abs(thisInFeet - otherInFeet) < 1e-6;
        }

        // toString override
        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // Method Overloading - Version 1
    public static void demonstrateLengthConversion(double value, LengthUnit from, LengthUnit to) {
        double result = QuantityLength.convert(value, from, to);
        System.out.println(value + " " + from + " = " + result + " " + to);
    }

    // Method Overloading - Version 2
    public static void demonstrateLengthConversion(QuantityLength length, LengthUnit to) {
        QuantityLength converted = length.convertTo(to);
        System.out.println(length + " = " + converted);
    }

    // Equality demonstration
    public static void demonstrateLengthEquality(QuantityLength l1, QuantityLength l2) {
        System.out.println("Are equal? " + l1.equals(l2));
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // Basic conversions
        demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCHES);
        demonstrateLengthConversion(3.0, LengthUnit.YARDS, LengthUnit.FEET);

        // Object-based conversion
        QuantityLength length = new QuantityLength(36, LengthUnit.INCHES);
        demonstrateLengthConversion(length, LengthUnit.YARDS);

        // Equality check
        QuantityLength l1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12, LengthUnit.INCHES);
        demonstrateLengthEquality(l1, l2);
    }
}