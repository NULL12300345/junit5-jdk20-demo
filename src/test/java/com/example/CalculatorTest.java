package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Kiểm tra phép cộng cơ bản")
    void testAdd() {
        assertEquals(5, calculator.add(2, 3), "2 + 3 phải bằng 5");
    }

    @ParameterizedTest
    @DisplayName("Kiểm thử tham số hóa cho phép cộng")
    @CsvSource({
            "1, 1, 2",
            "2, 3, 5",
            "10, 20, 30"
    })
    void testAddParameterized(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }

    @Test
    @DisplayName("Kiểm tra ngoại lệ khi chia cho 0")
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        }, "Phải bắn ra ngoại lệ IllegalArgumentException khi chia cho 0");
    }
    @Test
    @DisplayName("Kiểm tra đường đi với số âm cho path coverage")
    void testDivideNegativePath() {
        assertEquals(-3, calculator.divide(-6, 2), "-6 / 2 phải bằng -3");
    }
}
