import java.util.HashMap;
import java.util.Map;

public class Util {
    
    private static final int[] NOTES = {1000,500,100,50,10,5,2,1};
    
    public static Map<Integer,Integer> vendingMachine(int amount){
        Map<Integer,Integer> notes = new HashMap<>();
        calculate(amount,0,notes);
        return notes;
    }

    private static void calculate(int amount, int index, Map<Integer,Integer> notes) {
        
        if(amount == 0 || index == NOTES.length){
            return;
        }

        int note = NOTES[index];
        int count = amount / note;

        if(count > 0){
            notes.put(note, count);
            amount = amount % note;
        }

        calculate(amount, index+1, notes);
    }


    //To find the day of the weak
    public static int dayOfWeek(int m, int d, int y) {
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;
        return d0;
    }

    //temperaturConversion static functions
    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }
  
    //Monthly Loan Payment (EMI) static (utility) function
    public static double monthlyPayment(double P, int Y, double R) {
        double r = R / (12 * 100);
        int n = 12 * Y;
        return (P * r) / (1 - Math.pow(1 + r, -n));
    }

    //Square Root using Newton’s Method
    public static double sqrt(double c) {
        if (c < 0) throw new IllegalArgumentException("Negative number");

        double epsilon = 1e-15;
        double t = c;

        while (Math.abs(t - c / t) > epsilon * t) {
            t = (c / t + t) / 2.0;
        }
        return t;
    }

    //Decimal To Binary
    public static String toBinary(int n) {
        String binary = "";
        for (int i = 31; i >= 0; i--) {
            binary += ((n >> i) & 1);
        }
        return binary;
    }


    public static int swapNibbles(int n) {
        return ((n & 0x0F) << 4) | ((n & 0xF0) >> 4);
    }

    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    
}
