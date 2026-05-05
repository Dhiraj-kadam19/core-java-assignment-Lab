package com.demo;

import java.util.Scanner;

class Student {
	 
	     int studid;
	     String name;
	     int m1, m2, m3;

	     // Method to accept data
	     void accept() {
	         Scanner sc = new Scanner(System.in);

	         System.out.print("Enter Student ID: ");
	         studid = sc.nextInt();

	         System.out.print("Enter Name: ");
	         name = sc.next();

	         System.out.print("Enter marks of 3 subjects: ");
	         m1 = sc.nextInt();
	         m2 = sc.nextInt();
	         m3 = sc.nextInt();
	     }

	     // Method to display data
	     void display() {
	         System.out.println("Student ID: " + studid);
	         System.out.println("Name: " + name);
	         System.out.println("Marks: " + m1 + ", " + m2 + ", " + m3);
	         System.out.println("--------------------------");
	     }
	 


public static void main(String[] args) {
	 Student s1 = new Student();
        Student s2 = new Student();

        System.out.println("Enter details for Student 1:");
        s1.accept();

        System.out.println("\nEnter details for Student 2:");
        s2.accept();

        System.out.println("\n--- Student Information ---");
        s1.display();
        s2.display();
}
}

