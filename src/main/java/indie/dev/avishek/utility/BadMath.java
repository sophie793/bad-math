/* Copyright (C) 2026 Avishek Gorai avishek3@myyahoo.com

   bad-math is free software: you can redistribute it and/or modify
   it under the terms of the GNU General Public License as published by
   the Free Software Foundation, either version 3 of the License, or
   (at your option) any later version.

   bad-math is distributed in the hope that it will be useful,
   but WITHOUT ANY WARRANTY; without even the implied warranty of
   MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
   GNU General Public License for more details.

   You should have received a copy of the GNU General Public License
   along with bad-math.  If not, see <https:www.gnu.org/licenses/>.
*/

package indie.dev.avishek.utility;

/**
   This class contains better methods than Java's own Math class.
   @author Avishek Gorai
   @version 1.0.0
 */
public abstract class BadMath {
    public static int absoluteValue(int integer) {
        return BadMath.absExact(integer);
    }

    public static long absoluteValue(long integer) {
        return BadMath.absExact(integer);
    }

    public static long unsignedMultiply(long... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        long result = 1;

        for (long integer : integers) {
            result = BadMath.unsignedMultiplyExact(integer, result);
        }

        return result;
    }

    public static int unsignedMultiply(int... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        int result = 1;

        for (int integer : integers) {
            result = BadMath.unsignedMultiplyExact(integer, result);
        }

        return result;
    }

    public static long unsignedMultiply(long x, int y) {
        return BadMath.unsignedMultiplyExact(x, y);
    }

    public static long multiply(long x, int y) {
        return BadMath.multiplyExact(x, y);
    }

    public static long divide(long... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        long result = integers[0];

        for (int index = 1; index < integers.length; index = BadMath.increment(index)) {
            result = BadMath.divideExact(result, integers[index]);
        }

        return result;
    }

    public static int divide(int... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        int result = integers[0];

        for (int index = 1; index < integers.length; index = BadMath.increment(index)) {
            result = BadMath.divideExact(result, integers[index]);
        }

        return result;
    }

    public static long decrement(long integer) {
        return BadMath.decrementExact(integer);
    }

    public static long increment(long integer) {
        return BadMath.incrementExact(integer);
    }

    public static int decrement(int integer) {
        return BadMath.decrementExact(integer);
    }

    public static int increment(int integer) {
        return BadMath.incrementExact(integer);
    }

    public static int negate(int integer) {
        return BadMath.negateExact(integer);
    }

    public static long negate(long integer) {
        return BadMath.negateExact(integer);
    }

    /**
       Returns unsigned base raised to the power of exponent, throwing an exception if the result overflows an unsigned long. When exponent is 0, the returned value is 1.
       @param base The unsigned base.
       @param exponent The exponent.
       @return base raised to the power of exponent.
       @throws ArithmeticException when n is negative, or when the result overflows an unsigned long.
     */
    public static long unsignedPower(long base, int exponent) {
        return BadMath.unsignedPowExact(base, exponent);
    }

    public static int power(int base, int exponent) {
        return BadMath.powExact(base, exponent);
    }

    public static long unsignedPower(int base, int exponent) {
        return BadMath.unsignedPowExact(base, exponent);
    }

    public static long power(long base, int exponent) {
        return Math.powExact(base, exponent);
    }

    public static double getEulerConstant() {
        return BadMath.E;
    }

    public static double getPi() {
        return BadMath.PI;
    }

    public static double getTau() {
        return BadMath.TAU;
    }

    public static int maximum(int... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        int result = integers[0];
        for (int index = 1; index < integers.length; index = BadMath.increment(index)) {
            result = BadMath.max(result, integers[index]);
        }

        return result;
    }

    public static long maximum(long... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        long result = integers[0];
        for (int index = 1; index < integers.length; index = BadMath.increment(index)) {
            result = BadMath.max(result, integers[index]);
        }

        return result;
    }

    public static double maximum(double... numbers) {
        if (numbers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        double result = numbers[0];
        for (int index = 1; index < numbers.length; index = BadMath.increment(index)) {
            result = BadMath.max(result, numbers[index]);
        }

        return result;
    }

    public static int minimum(int... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        int result = integers[0];
        for (int index = 1; index < integers.length; index = BadMath.increment(index)) {
            result = BadMath.min(result, integers[index]);
        }

        return result;
    }

    public static long minimum(long... integers) {
        if (integers.length == 0) {
            throw new IllegalArgumentException("Expected at least one argument.");
        }

        long result = integers[0];
        for (int index = 1; index < integers.length; index = BadMath.increment(index)) {
            result = BadMath.min(result, integers[index]);
        }

        return result;
    }

    public static double minimum(double... numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Expected at least one argument.");
        }

        double result = numbers[0];
        for (int index = 1; index < numbers.length; index = BadMath.increment(index)) {
            result = BadMath.min(result, numbers[index]);
        }

        return result;
    }

    public static int add(int... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        int result = 0;

        for (int integer : integers) {
            result = BadMath.addExact(result, integer);
        }

        return result;
    }

    public static long add(long... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        long result = 0;

        for (long integer : integers) {
            result = BadMath.addExact(result, integer);
        }

        return result;
    }

    public static int subtract(int... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        int result = integers[0];

        for (int index = 1; index < integers.length; index = BadMath.increment(index)) {
            result = BadMath.subtractExact(result, integers[index]);
        }

        return result;
    }

    public static long subtract(long... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        long result = integers[0];

        for (int index = 1; index < integers.length; index = BadMath.increment(index)) {
            result = BadMath.subtractExact(result, integers[index]);
        }

        return result;
    }

    public static int multiply(int... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        int result = 1;

        for (int integer : integers) {
            result = BadMath.multiplyExact(integer, result);
        }

        return result;
    }

    public static long multiply(long... integers) {
        if (integers.length < 2) {
            throw new IllegalArgumentException("Expected at least two arguments.");
        }

        long result = 1;

        for (long integer : integers) {
            result = BadMath.multiplyExact(integer, result);
        }

        return result;
    }

    protected static final double E = Math.E;

    protected static final double PI = Math.PI;

    protected static final double TAU = Math.TAU;

    public static long abs(long a) {
        return Math.abs(a);
    }

    public static int abs(int a) {
        return Math.abs(a);
    }

    public static double abs(double a) {
        return Math.abs(a);
    }

    public static double sin(double a) {
        return Math.sin(a);
    }

    public static double cos(double a) {
        return Math.cos(a);
    }

    public static double tan(double a) {
        return Math.tan(a);
    }

    public static double atan2(double x, double y) {
        return Math.atan2(x, y);
    }

    public static double sqrt(double a) {
        return Math.sqrt(a);
    }

    public static double log(double a) {
        return Math.log(a);
    }

    public static double log10(double a) {
        return Math.log10(a);
    }

    public static double pow(double x, double y) {
        return Math.pow(x, y);
    }

    public static double exp(double a) {
        return Math.exp(a);
    }

    public static int min(int x, int y) {
        return Math.min(x, y);
    }

    public static long min(long x, long y) {
        return Math.min(x, y);
    }

    public static double min(double x, double y) {
        return Math.min(x, y);
    }

    public static long max(long a, long b) {
        return Math.max(a, b);
    }

    public static int max(int a, int b) {
        return Math.max(a, b);
    }

    public static double max(double a, double b) {
        return Math.max(a, b);
    }

    public static double floor(double a) {
        return Math.floor(a);
    }

    public static double ceil(double a) {
        return Math.ceil(a);
    }

    public static double rint(double a) {
        return Math.rint(a);
    }

    public static long round(double a) {
        return Math.round(a);
    }

    public static double tanh(double a) {
        return Math.tanh(a);
    }

    public static double cbrt(double a) {
        return Math.cbrt(a);
    }

    public static int addExact(int x, int y) {
        return Math.addExact(x, y);
    }

    public static long addExact(long x, long y) {
        return Math.addExact(x, y);
    }

    public static int decrementExact(int a) {
        return Math.decrementExact(a);
    }

    public static long decrementExact(long a) {
        return Math.decrementExact(a);
    }

    public static long incrementExact(long a) {
        return Math.incrementExact(a);
    }

    public static int incrementExact(int a) {
        return Math.incrementExact(a);
    }

    public static long multiplyExact(long a, long b) {
        return Math.multiplyExact(a, b);
    }

    public static int multiplyExact(int a, int b) {
        return Math.multiplyExact(a, b);
    }

    public static long multiplyExact(long a, int b) {
        return Math.multiplyExact(a, b);
    }

    public static long multiplyHigh(long x, long y) {
        return Math.multiplyHigh(x, y);
    }

    public static long unsignedMultiplyHigh(long x, long y) {
        return Math.unsignedMultiplyHigh(x, y);
    }

    public static long negateExact(long a) {
        return Math.negateExact(a);
    }

    public static int negateExact(int a) {
        return Math.negateExact(a);
    }

    public static int subtractExact(int x, int y) {
        return Math.subtractExact(x, y);
    }

    public static long subtractExact(long x, long y) {
        return Math.subtractExact(x, y);
    }

    public static double fma(double a, double b, double c) {
        return Math.fma(a, b, c);
    }

    public static double copySign(double a, double b) {
        return Math.copySign(a, b);
    }

    public static double signum(double a) {
        return Math.signum(a);
    }

    public static int clamp(long a, int b, int c) {
        return Math.clamp(a, b, c);
    }

    public static double clamp(double a, double b, double c) {
        return Math.clamp(a, b, c);
    }

    public static long clamp(long a, long b, long c) {
        return Math.clamp(a, b, c);
    }

    public static double scalb(double a, int b) {
        return Math.scalb(a, b);
    }

    public static int getExponent(double a) {
        return Math.getExponent(a);
    }

    public static long floorMod(long x, long y) {
        return Math.floorMod(x, y);
    }

    public static int floorMod(int x, int y) {
        return Math.floorMod(x, y);
    }

    public static int floorMod(long x, int y) {
        return Math.floorMod(x, y);
    }

    public static double asin(double a) {
        return Math.asin(a);
    }

    public static double acos(double a) {
        return Math.acos(a);
    }

    public static double atan(double a) {
        return Math.atan(a);
    }

    public static double IEEEremainder(double f1, double f2) {
        return Math.IEEEremainder(f1, f2);
    }

    public static long floorDiv(long x, long y) {
        return Math.floorDiv(x, y);
    }

    public static long floorDiv(long x, int y) {
        return Math.floorDiv(x, y);
    }

    public static int floorDiv(int x, int y) {
        return Math.floorDiv(x, y);
    }

    public static long ceilDiv(long x, long y) {
        return Math.ceilDiv(x, y);
    }

    public static long ceilDiv(long x, int y) {
        return Math.ceilDiv(x, y);
    }

    public static int ceilDiv(int x, int y) {
        return Math.ceilDiv(x, y);
    }

    public static int ceilMod(int x, int y) {
        return Math.ceilMod(x, y);
    }

    public static long ceilMod(long x, long y) {
        return Math.ceilMod(x, y);
    }

    public static int ceilMod(long x, int y) {
        return Math.ceilMod(x, y);
    }

    public static double sinh(double a) {
        return Math.sinh(a);
    }

    public static double cosh(double a) {
        return Math.cosh(a);
    }

    public static double hypot(double a, double b) {
        return Math.hypot(a, b);
    }

    public static double expm1(double a) {
        return Math.expm1(a);
    }

    public static double log1p(double a) {
        return Math.log1p(a);
    }

    public static int unsignedMultiplyExact(int x, int y) {
        return Math.unsignedMultiplyExact(x, y);
    }

    public static long unsignedMultiplyExact(long x, long y) {
        return Math.unsignedMultiplyExact(x, y);
    }

    public static long unsignedMultiplyExact(long x, int y) {
        return Math.unsignedMultiplyExact(x, y);
    }

    public static double toRadians(double degree_angle) {
        return Math.toRadians(degree_angle);
    }

    public static double toDegrees(double radian_angle) {
        return Math.toDegrees(radian_angle);
    }

    public static double random() {
        return Math.random();
    }

    public static int divideExact(int x, int y) {
        return Math.divideExact(x, y);
    }

    public static long divideExact(long x, long y) {
        return Math.divideExact(x, y);
    }

    public static int floorDivExact(int x, int y) {
        return Math.floorDivExact(x, y);
    }

    public static long floorDivExact(long x, long y) {
        return Math.floorDivExact(x, y);
    }

    public static long ceilDivExact(long x, long y) {
        return Math.ceilDivExact(x, y);
    }

    public static int ceilDivExact(int x, int y) {
        return Math.ceilDivExact(x, y);
    }

    public static int toIntExact(long value) {
        return Math.toIntExact(value);
    }

    public static long multiplyFull(int x, int y) {
        return Math.multiplyFull(x, y);
    }

    public static long absExact(long a) {
        return Math.absExact(a);
    }

    public static int absExact(int a) {
        return Math.absExact(a);
    }

    public static double ulp(double a) {
        return Math.ulp(a);
    }

    public static double nextAfter(double a, double b) {
        return Math.nextAfter(a, b);
    }

    public static double nextUp(double a) {
        return Math.nextUp(a);
    }

    public static double nextDown(double a) {
        return Math.nextDown(a);
    }

    public static int powExact(int base, int exponent) {
        return Math.powExact(base, exponent);
    }

    public static long powExact(long base, int exponent) {
        return Math.powExact(base, exponent);
    }

    public static long unsignedPowExact(long base, int exponent) {
        return Math.unsignedPowExact(base, exponent);
    }

    public static int unsignedPowExact(int base, int exponent) {
        return Math.unsignedPowExact(base, exponent);
    }
}
