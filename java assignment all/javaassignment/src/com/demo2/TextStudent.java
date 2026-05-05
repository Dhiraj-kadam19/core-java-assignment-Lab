package com.demo2;

import java.util.Scanner;

public class TextStudent {
private static Student[] Sarr;

public static void main(String[]args) {
	int choice=0;
	Scanner sc=new Scanner(System.in);
	
	do{
		System.out.println("1.displayall student\n2.search by id\n3.search by name\n");
		System.out.println("4.calculate by gpa\n5.Exit\nENTER YOUR CHOICE");
		
		 	choice=sc.nextInt();
		
		switch(choice) {
		
		case 1->{ 
			
			System.out.println("DIsplayall student");
			Student[] arr=StudentService.alldisplay();
			for(Student s:arr) {
				if(s!=null) {
					
					System.out.println(s);
	 			}else {
					System.out.println("not found");
				}
				
			}
			
			 
			
			
		}
		case 2->{
			System.out.println("<<<<<<<<<<<<<<find by id >>>>>>>>>");
			System.out.println("ENTER ID");
			int id=sc.nextInt();
			Student s =StudentService.findbyid(id);
		for(Student s1:Sarr) {
			if(s1!=null) {
				
				System.out.println("found succcessfully");
			}else {
				
				System.out.println("not found");
			}
		}
			
			
		}
		case 3->{
			System.out.println("<<<<<<<<<<search by name>>>>>>>>>>>>>");
			System.out.println("Enter name to search");
			String nm=sc.next();
			Object Studentservice;
			Student[] arr=StudentService.findByName(nm); 
			if(arr!=null) {
				for(Student s:arr) {
					if(s!=null) {
						System.out.println(s);
					}else {
						break;
					}
				}
			}else {
				System.out.println("not found");
			}
		}
			
			
		
		case 4->{
			System.out.println("<<<<<<<<<<<< CALCULATE BY GPA   >>>>>>>>>>>>>");
			Student[] arr=StudentService.Calculatebygpa();
			//gpa=(1/3)*m1+(1/2)*m2+(1/4)*m3
			
			
			
		
			
		}
		case 5->{
			 sc.close();
			 System.out.println("");
			
		}
		default->{
				
			System.out.println("wrong choice");	
			
			}
		}
		
		 }while (choice!=9);
	
	
	}
}



	

