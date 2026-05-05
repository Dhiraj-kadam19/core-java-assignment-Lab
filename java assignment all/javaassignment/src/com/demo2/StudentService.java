package com.demo2;

import java.util.Date;

public class StudentService {

static int count;
private static Student[] sarr;
static {
	sarr =new Student[100];
	
	sarr[0]=new Student(12,"ashu",23,44,55,count, new Date());
	
}
	public static Student[] alldisplay() {
		
		return sarr;
	}
	public static Student findbyid(int sid) {
	for(int i=0;i<sarr.length;i++) {
		
		if(sarr[i].getSid()==sid) {
			return sarr[i];
		}
		 
	}
	return null;
	
	}
	public static Student[] findByName(String nm) {
		Student[] arr=new Student[count];
		int i=0;
		for(Student s:sarr) {
			if(s!=null) {
					  if(s.getName().equals(nm)) {
						  arr[i]=s;
						  i++;
					  }
			}else { 
				break;
			}
		}
		if(i>0) {
			return arr;
		}
		return null;
	

	
	}
	public static Student[] Calculatebygpa() {
		Student[] arr=new Student[count];
		return arr;
		
		
		
	
	}

        }
	
