
package com.example1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class calcutest {

    @Test
    public void testAddition() {
        assertEquals(10, 5 + 5);
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, 10 - 5);
    }

    @Test
    public void testMultiplication() {
        assertEquals(25, 5 * 5);
    }

    @Test
    public void testDivision() {
        assertEquals(5, 25 / 5);
    }
}
