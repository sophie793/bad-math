/* Copyright (C) 2026 avishek3 avishek3@myyahoo.com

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

package indie.avishek3;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import indie.avishek3.BadMath;

public class BadMathTest {
    @Test
    public void shouldAnswerWithTrue() {
        Assertions.assertEquals(30, BadMath.addExact(10, 10, 10));
    }
}
