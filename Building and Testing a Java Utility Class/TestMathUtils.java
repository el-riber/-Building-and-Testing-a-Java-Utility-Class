
public class TestMathUtils {
    public static void main(String[] args) {
        System.out.println("=== MathUtils Demo ===");

        // ----- Normal cases (at least 3) -----
        System.out.println("add(5, 7) = " + MathUtils.add(5, 7));                 // 12
        System.out.println("subtract(10, 3) = " + MathUtils.subtract(10, 3));     // 7
        System.out.println("multiply(4, 6) = " + MathUtils.multiply(4, 6));       // 24
        System.out.println("divide(20, 5) = " + MathUtils.divide(20, 5));         // 4.0

        // ----- Edge cases (at least 3) -----
        System.out.println("divide(5, 0) = " + MathUtils.divide(5, 0));           // NaN
        System.out.println("add(-2, 2) = " + MathUtils.add(-2, 2));               // 0
        System.out.println("multiply(0, 12345) = " + MathUtils.multiply(0, 12345)); // 0

        // More edges
        System.out.println("subtract(Integer.MIN_VALUE, 1) = " +
                MathUtils.subtract(Integer.MIN_VALUE, 1)); // wraps (documented below)
        System.out.println("divide(-7, 2) = " + MathUtils.divide(-7, 2));         // -3.5

        // ----- OPTIONAL
        try {
            System.out.println("safeAdd(Integer.MAX_VALUE, 1) = "
                    + MathUtils.safeAdd(Integer.MAX_VALUE, 1));
        } catch (ArithmeticException ex) {
            System.out.println("safeAdd overflow caught: " + ex.getMessage());
        }

        try {
            System.out.println("safeMultiply(100000, 100000) = "
                    + MathUtils.safeMultiply(100000, 100000));
        } catch (ArithmeticException ex) {
            System.out.println("safeMultiply overflow caught: " + ex.getMessage());
        }

        System.out.println("=== Done ===");
    }
}
