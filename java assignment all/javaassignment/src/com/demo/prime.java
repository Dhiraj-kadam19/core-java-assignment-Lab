package com.demo;

import java.util.Scanner;

public class prime {
//	Accept 3 numbers from command line arguments. If number is prime, then print the table of
//	the number. Other wise divide number by 10 and display output
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Accept 3 numbers
	        System.out.println("Enter 3 numbers:");
	        
	        for (int k = 1; k <= 3; k++) {
	            int num = sc.nextInt();

	            if (isPrime(num)) {
	                System.out.println("\n" + num + " is Prime. Table:");
	                for (int i = 1; i <= 10; i++) {
	                    System.out.println(num + " x " + i + " = " + (num * i));
	                }
	            } else {
	                System.out.println("\n" + num + " is Not Prime.");
	                System.out.println("After dividing by 10: " + (num / 10.0));
	            }
	        }

	        sc.close();
	    }

	    // Function to check prime
	    static boolean isPrime(int n) {
	        if (n <= 1)
	            return false;

	        for (int i = 2; i <= n / 2; i++) {
	            if (n % i == 0)
	                return false;
	        }
	        return true;
	    }
	}

