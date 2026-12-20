import java.util.*;

public class Task8 {
    static class Fraction {
        int numerator, denominator;

        Fraction(int numerator, int denominator) {
            this.numerator = numerator;
            this.denominator = denominator;
        }

        static int gcd(int a, int b) {
            return b == 0 ? Math.abs(a) : gcd(b, a % b);
        }

        Fraction add(Fraction o) {
            int num = numerator * o.denominator + o.numerator * denominator;
            int den = denominator * o.denominator;
            int g = gcd(num, den);
            return new Fraction(num / g, den / g);
        }

        @Override
        public String toString() {
            return numerator + "/" + denominator;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fraction a = new Fraction(sc.nextInt(), sc.nextInt());
        Fraction b = new Fraction(sc.nextInt(), sc.nextInt());
        System.out.println(a.add(b));
    }
}
