package com.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for prime number operations.
 */
public class PrimeUtils {
    
    /**
     * Check if a number is prime.
     * @param n number to check
     * @return true if prime
     */
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Generate all primes up to n.
     * @param n upper limit
     * @return list of primes
     */
    public static List<Integer> primesUpTo(int n) {
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }
        return primes;
    }
}
