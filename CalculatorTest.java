package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    public void testAddition() {
        Calculator c = new Calculator();
        assertEquals(30, c.add(10, 20));
    }

    @Test
    public void testSubtraction() {
        Calculator c = new Calculator();
        assertEquals(10, c.subtract(20, 10));
    }
}