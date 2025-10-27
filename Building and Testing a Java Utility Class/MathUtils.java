
public class MathUtils {

   
    public static int add(int a, int b) {
        return a + b;
    }

   
    public static int subtract(int a, int b) {
        return a - b;
    }

    
    public static int multiply(int a, int b) {
        return a * b;
    }

 
    public static double divide(int a, int b) {
        if (b == 0) return Double.NaN;
        return (double) a / b;
    }

    
    public static int safeAdd(int a, int b) {
        long r = (long) a + b;
        if (r > Integer.MAX_VALUE || r < Integer.MIN_VALUE) {
            throw new ArithmeticException("Integer overflow in add");
        }
        return (int) r;
    }

    public static int safeMultiply(int a, int b) {
        long r = (long) a * b;
        if (r > Integer.MAX_VALUE || r < Integer.MIN_VALUE) {
            throw new ArithmeticException("Integer overflow in multiply");
        }
        return (int) r;
    }
}
