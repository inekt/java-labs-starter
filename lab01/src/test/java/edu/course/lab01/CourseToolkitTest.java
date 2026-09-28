package edu.course.lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CourseToolkitTest {

    @Test
    void returnsTrueForEvenNumber() {
        boolean result = CourseToolkit.isEven(8);

        assertTrue(result);
    }

    @Test
    void returnsFalseForOddNumber() {
        boolean result = CourseToolkit.isEven(7);

        assertFalse(result);
    }

    @Test
    void returnsTrueForZero() {
        boolean result = CourseToolkit.isEven(0);

        assertTrue(result);
    }

    @Test
    void returnsTrueForNegativeEvenNumber() {
        boolean result = CourseToolkit.isEven(-8);

        assertTrue(result);
    }

        // --- простое ---

    @Test
    void isPrime_returnsFalseForNumbersBelowTwo() {
        assertFalse(CourseToolkit.isPrime(-5));
        assertFalse(CourseToolkit.isPrime(0));
        assertFalse(CourseToolkit.isPrime(1));
    }

    @Test
    void isPrime_returnsTrueForTwo() {
        assertTrue(CourseToolkit.isPrime(2));
    }

    @Test
    void isPrime_returnsTrueForPrimeNumbers() {
        assertTrue(CourseToolkit.isPrime(3));
        assertTrue(CourseToolkit.isPrime(13));
        assertTrue(CourseToolkit.isPrime(97));
    }

    @Test
    void isPrime_returnsFalseForCompositeNumbers() {
        assertFalse(CourseToolkit.isPrime(4));
        assertFalse(CourseToolkit.isPrime(100));
    }

    @Test
    void isPrime_returnsFalseForSquareOfPrime() {
        assertFalse(CourseToolkit.isPrime(49));   // 7 * 7
        assertFalse(CourseToolkit.isPrime(121));  // 11 * 11
    }

    // --- палиндром ---

    @Test
    void isPalindrome_returnsTrueForPalindrome() {
        assertTrue(CourseToolkit.isPalindrome("шалаш"));
        assertTrue(CourseToolkit.isPalindrome("abba"));
    }

    @Test
    void isPalindrome_returnsFalseForNonPalindrome() {
        assertFalse(CourseToolkit.isPalindrome("java"));
    }

    @Test
    void isPalindrome_isCaseSensitive() {
        assertFalse(CourseToolkit.isPalindrome("Шалаш"));
    }

    @Test
    void isPalindrome_throwsForNull() {
        assertThrows(IllegalArgumentException.class,
                () -> CourseToolkit.isPalindrome(null));
    }

    // --- среднее ---

    @Test
    void average_returnsFractionalResult() {
        assertEquals(2.5, CourseToolkit.average(new int[]{2, 3}), 1e-9);
    }

    @Test
    void average_handlesNegativeValues() {
        assertEquals(-2.0, CourseToolkit.average(new int[]{-1, -3}), 1e-9);
    }

    @Test
    void average_throwsForNull() {
        assertThrows(IllegalArgumentException.class,
                () -> CourseToolkit.average(null));
    }

    @Test
    void average_throwsForEmptyArray() {
        assertThrows(IllegalArgumentException.class,
                () -> CourseToolkit.average(new int[]{}));
    }

    @Test
    void average_doesNotModifyInputArray() {
        int[] values = {1, 2, 3};
        CourseToolkit.average(values);
        assertArrayEquals(new int[]{1, 2, 3}, values);
    }
}
