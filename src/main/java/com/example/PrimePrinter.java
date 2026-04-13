package com.example;

import java.util.List;

/**
 * Main application to print prime numbers up to a given limit.
 */
public class PrimePrinter {
    
    public static void main(String[] args) {
        int limit = 50; // default
        if (args.length > 0) {
            try {
                limit = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid argument. Using default limit 50.");
            }
        }
        
        List<Integer> primes = PrimeUtils.primesUpTo(limit);
        
        System.out.println("Prime numbers up to " + limit + ":");
        primes.forEach(p -> System.out.print(p + " "));
        System.out.println();
        
        System.out.println("Total primes: " + primes.size());
    }
}
