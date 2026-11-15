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

package indie.dev.avishek;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import indie.dev.avishek.utility.BadMath;

public class BadMathTest {
    @Test
    public void testZeroArgumentAdd() {
        Assertions.assertThrowsExactly(IllegalArgumentException.class, () -> BadMath.add());
    }

    @Test
    public void testSingleArgumentAdd() {
        Assertions.assertThrowsExactly(IllegalArgumentException.class, () -> BadMath.add(34));
    }

    @Test
    public void testZeroArgumentSubtract() {
        Assertions.<IllegalArgumentException>assertThrows(IllegalArgumentException.class, () -> BadMath.subtract());
    }

    @Test
    public void testSingleArgumentSubtract() {
        Assertions.<IllegalArgumentException>assertThrows(IllegalArgumentException.class, () -> BadMath.subtract(44));
    }

    @Test
    public void testZeroArgumentDivide() {
        Assertions.<IllegalArgumentException>assertThrows(IllegalArgumentException.class, () -> BadMath.divide());
    }

    @Test
    public void testSingleArgumentDivide() {
        Assertions.<IllegalArgumentException>assertThrows(IllegalArgumentException.class, () -> BadMath.divide(45));
    }

    @Test
    public void testZeroArgumentMultiply() {
        Assertions.assertThrowsExactly(IllegalArgumentException.class, () -> BadMath.multiply());
    }

    @Test
    public void testSingleArgumentMultiply() {
        Assertions.assertThrowsExactly(IllegalArgumentException.class, () -> BadMath.multiply(44));
    }

    @Test
    public void testZeroArgumentMaximum() {
        Assertions.<IllegalArgumentException>assertThrows(IllegalArgumentException.class, () -> BadMath.maximum());
    }

    @Test
    public void testSingleArgumentMaximum() {
        Assertions.<IllegalArgumentException>assertThrows(IllegalArgumentException.class, () -> BadMath.maximum(45));
    }

    @Test
    public void testZeroArgumentMinimum() {
        Assertions.<IllegalArgumentException>assertThrows(IllegalArgumentException.class, () -> BadMath.minimum());
    }

    @Test
    public void testSingleArgumentMinimum() {
        Assertions.<IllegalArgumentException>assertThrows(IllegalArgumentException.class, () -> BadMath.minimum(66));
    }
}
