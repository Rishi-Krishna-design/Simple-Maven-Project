package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for PrimeUtils.
 */
public class PrimeUtilsTest {
    
    @Test
    @DisplayName("Test isPrime for small primes")
    void testIsPrimeSmallPrimes() {
        assertTrue(PrimeUtils.isPrime(2));
        assertTrue(PrimeUtils.isPrime(3));
        assertTrue(PrimeUtils.isPrime(5));
        assertTrue(PrimeUtils.isPrime(11));
    }
    
    @Test
    @DisplayName("Test isPrime for non-primes")
    void testIsPrimeNonPrimes() {
        assertFalse(PrimeUtils.isPrime(1));
        assertFalse(PrimeUtils.isPrime(4));
        assertFalse(PrimeUtils.isPrime(9));
        assertFalse(PrimeUtils.isPrime(15));
    }
    
    @Test
    @DisplayName("Test primesUpTo")
    void testPrimesUpTo() {
        List<Integer> primes10 = PrimeUtils.primesUpTo(10);
        assertEquals(4, primes10.size());
        assertEquals(List.of(2,3,5,7), primes10);
        
        List<Integer> primes20 = PrimeUtils.primesUpTo(20);
        assertEquals(8, primes20.size());
    }
}
