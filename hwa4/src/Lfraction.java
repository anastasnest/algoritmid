import java.util.*;

import static java.lang.Math.round;

/** This class represents fractions of form n/d where n and d are long integer
 * numbers. Basic operations and arithmetics for fractions are provided.
 * Algorithms for finding GCD through Euclidean Algorithm and LCM through GCD - Gemini
 */
public class Lfraction implements Comparable<Lfraction> {

    /** Main method. Different tests. */
    public static void main (String[] param) {
        double rnd = Math.random();
        Lfraction fr = Lfraction.valueOf(rnd);
        System.out.println(rnd==fr.toDouble());
    }

    private long numerator;
    private long denominator;

    /** Constructor.
     * @param a numerator
     * @param b denominator > 0
     */
    public Lfraction (long a, long b) {
        if (b == 0) {
            throw new ArithmeticException("Denominator cannot be zero");
        }
        if (b < 0) {
            this.denominator = -b;
            this.numerator = -a;
        } else {
            this.numerator = a;
            this.denominator = b;
        }
        simplifyFraction();
    }

    /** Public method to access the numerator field.
     * @return numerator
     */
    public long getNumerator() {
        return numerator;
    }

    /** Public method to access the denominator field.
     * @return denominator
     */
    public long getDenominator() {
        return denominator;
    }

    /** Conversion to string.
     * @return string representation of the fraction
     */
    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    /** Equality test.
     * @param m second fraction
     * @return true if fractions this and m are equal
     */
    @Override
    public boolean equals (Object m) {
        if (m == null || this.getClass() != m.getClass()) {
            return false;
        }

        Lfraction other = (Lfraction) m;

        return this.numerator == other.numerator && this.denominator == other.denominator;
    }

    /** Hashcode has to be the same for equal fractions and in general, different
     * for different fractions.
     * @return hashcode
     */
    @Override
    public int hashCode() {
        return Objects.hash(numerator, denominator);
    }

    /** Sum of fractions.
     * @param m second addend
     * @return this+m
     */
    public Lfraction plus (Lfraction m) {
        long resultDenominator = findLCM(denominator, m.denominator);
        long resultNumerator = numerator * (resultDenominator / denominator) + m.numerator * (resultDenominator / m.denominator);

        return new Lfraction(resultNumerator, resultDenominator);
    }

    /** Multiplication of fractions.
     * @param m second factor
     * @return this*m
     */
    public Lfraction times (Lfraction m) {
        long newNumerator = this.numerator * m.numerator;
        long newDenominator = this.denominator * m.denominator;

        return new Lfraction (newNumerator, newDenominator);
    }

    /** Inverse of the fraction. n/d becomes d/n.
     * @return inverse of this fraction: 1/this
     */
    public Lfraction inverse() {
        long newDenominator = numerator;
        if (newDenominator == 0) {
            throw new ArithmeticException("The fraction " + this + " cannot be inversed since denominator cannot be zero.");
        }

        long newNumerator = denominator;

        if (newDenominator < 0) {
            newNumerator *= -1;
            newDenominator *= -1;
        }

        return new Lfraction(newNumerator, newDenominator);
    }

    /** Opposite of the fraction. n/d becomes -n/d.
     * @return opposite of this fraction: -this
     */
    public Lfraction opposite() {
        return new Lfraction(- numerator, denominator);
    }

    /** Difference of fractions.
     * @param m subtrahend
     * @return this-m
     */
    public Lfraction minus (Lfraction m) {
        long resultDenominator = findLCM(denominator, m.denominator);
        long resultNumerator = numerator * (resultDenominator / denominator) - m.numerator * (resultDenominator / m.denominator);

        return new Lfraction(resultNumerator, resultDenominator);
    }

    /** Quotient of fractions.
     * @param m divisor
     * @return this/m
     */
    public Lfraction divideBy (Lfraction m) {
        if (m.numerator == 0) {
            throw new ArithmeticException("Cannot divide " + this + " by " + m + " because division by zero is prohibited");
        }

        return new Lfraction(this.numerator * m.denominator, this.denominator * m.numerator);
    }

    /** Comparision of fractions.
     * @param m second fraction
     * @return -1 if this < m; 0 if this==m; 1 if this > m
     */
    @Override
    public int compareTo (Lfraction m) {
        Lfraction resultFraction = minus(m);

        long resultNumerator = resultFraction.numerator;

        if (resultNumerator < 0L) {
            return -1;
        } else if (resultNumerator == 0L) {
            return 0;
        } else  {
            return 1;
        }
    }

    /** Clone of the fraction.
     * @return new fraction equal to this
     */
    @Override
    public Object clone() throws CloneNotSupportedException {
        return new Lfraction(numerator, denominator);
    }

    /** Integer part of the (improper) fraction.
     * @return integer part of this fraction
     */
    public long integerPart() {
        return numerator / denominator;
    }

    /** Extract fraction part of the (improper) fraction
     * (a proper fraction without the integer part).
     * @return fraction part of this fraction
     */
    public Lfraction fractionPart() {
        long resultNumerator = numerator - integerPart() * denominator;
        return new Lfraction(resultNumerator, denominator);
    }

    /** Approximate value of the fraction.
     * @return real value of this fraction
     */
    public double toDouble() {
        return (double) numerator / denominator;
    }

    /** Double value f presented as a fraction with denominator d > 0.
     * @param f real number
     * @param d positive denominator for the result
     * @return f as an approximate fraction of form n/d
     */
    public static Lfraction toLfraction (double f, long d) {
        return new Lfraction(round(f * d), d);
    }

    /** Conversion from string to the fraction. Accepts strings of form
     * that is defined by the toString method.
     * @param s string form (as produced by toString) of the fraction
     * @return fraction represented by s
     */
    public static Lfraction valueOf (String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '/') {
                count++;
                if (count == 2) {
                    throw new RuntimeException("Too many \"/\" in expression \"" + s + "\". Cannot be turned into fraction");
                }
            }
        }

        String[] parts = s.split("/");

        long numerator;
        try {
            numerator = Long.parseLong(parts[0]);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid numerator: " + parts[0] + " in expression \"" + s + "\". Cannot be turned into fraction");
        }

        long denominator;
        if (count == 1) {
            try {
                denominator = Long.parseLong(parts[1]);
            } catch (NumberFormatException e) {
                throw new RuntimeException("Invalid denominator: " + parts[1] + " in expression \"" + s + "\". Cannot be turned into fraction");
            }
        } else {
            denominator = 1L;
        }

        return new Lfraction(numerator, denominator);
    }

    public static Lfraction valueOf (double df) {
        if (Double.isNaN(df) || Double.isInfinite(df)) {
            throw new RuntimeException("Cannot convert non-finite double: " + df);
        }

        if (df == 0.0) {
            return new Lfraction(0, 1);
        }

        //get the sign
        boolean negative = df < 0;
        if (negative) {
            df = -df;
        }

        long maxDen = 150_000_000L;
        long n0 = 0, d0 = 1;  //first fraction
        long n1 = 1, d1 = 0;  //second fraction
        //formula: n2 = a * n1 + n0
        //         d2 = a * d1 + d0
        //a = floor(x) - element of the continued fraction

        double x = df; //current remainder
        while (true) {
            long a = (long) Math.floor(x);
            long n2 = a * n1 + n0;
            long d2 = a * d1 + d0;
            if (d2 > maxDen) {
                break;
            } //denom restrictions

            double approx = (double) n2 / (double) d2;
            if (Double.doubleToLongBits(approx) == Double.doubleToLongBits(df)) {
                //found exact
                return new Lfraction(negative ? -n2 : n2, d2);
            }

            //next step
            n0 = n1;
            d0 = d1; //move pre-previous to previous
            n1 = n2;
            d1 = d2; //new became previous
            x = 1.0 / (x - a); //go to the tail of the fraction
            if (Double.isInfinite(x)) {
                break;
            }
            //if x is infinite, we reached the end
        }
            //if no exact match - take last acceptable closest and return the sign
            long num;
            if (negative) {
                num = -n1;
            } else {
                num = n1;
            }
            return new Lfraction(num, d1);

    }

    /** Private method to simplify the fraction.
     *
     */
    private void simplifyFraction () {
        long number1 = numerator;

        if (number1 == 0L) {
            this.denominator = 1L;
            return;
        }

        if (number1 == 1L || number1 == -1L) {
            return;
        }


        long number2 = denominator;

        if (number2 == 1L) {
            return;
        }

        long gcd = findGCD(number1, number2);

        this.numerator = numerator / gcd;
        this.denominator = denominator / gcd;
    }


    /** Private static method to find the least common multiple of two given numbers.
     * @param number1 first number
     * @param number2 second number
     * @return the LCM
     */
    private static long findLCM(long number1, long number2) {
        long gcd = findGCD(number1, number2);
        return number1 * number2 / gcd;
    }

    /** Private static method to find the greatest common divisor of two given numbers.
     * @param number1 first number
     * @param number2 second number
     * @return the GCD
     */
    private static long findGCD(long number1, long number2) {
        if (number1 < 0L) {
            number1 = -number1;
        }

        if (number2 > number1) {
            long numberHolder = number1;
            number1 = number2;
            number2 = numberHolder;
        }

        while (number2 > 0L) {
            long newNumber2 = number1 % number2;
            number1 = number2;
            number2 = newNumber2;
        }

        return number1;
    }
}

