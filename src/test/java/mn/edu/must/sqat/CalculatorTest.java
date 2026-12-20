package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }



    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }



    @Test
    @DisplayName("multiply: үр дүн энгийн тохиолдол")
    void multiplyBasic() {
        assertEquals(15, calc.multiply(3, 5));
    }

    @Test
    @DisplayName("multiply: нэг сөрөг тоо")
    void multiplyOneNegative() {
        assertEquals(-21, calc.multiply(7, -3));
    }

    @Test
    @DisplayName("multiply: хоёр сөрөг тоо")
    void multiplyBothNegative() {
        assertEquals(32, calc.multiply(-4, -8));
    }

    @Test
    @DisplayName("multiply: 0-ээр")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(10, 0));
    }



    @Test
    @DisplayName("divide: энгийн тохиолдол")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));

    }
    @Test
    @DisplayName("divide: таслагдах хуваалт")
    void divideRemainder() {
        assertEquals(3, calc.divide(13, 4));

    }
    @Test
    @DisplayName("divide: тэгээр хуваах")
    void divideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(3, 0));
    }
}
