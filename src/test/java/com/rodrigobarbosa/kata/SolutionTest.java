package com.rodrigobarbosa.kata;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    @Test
    @DisplayName("Unit tests starter -> Hello World!")
    void testSolution() {
        Solution solution = new Solution();
        assertEquals("Hello World!", solution.hello(), "Should return \"Hello World!\"");
    }

}
