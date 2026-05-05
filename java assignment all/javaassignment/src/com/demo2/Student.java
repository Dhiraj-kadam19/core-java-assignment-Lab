package com.demo2;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Student {
//	3. Write a menu driven program to maintain student information. Modify Student class
//	created in previous assignment. Add a member gpa in student class, add a function in
//	student class to return GPA of a student
//	calculateGPA()
//	gpa=(1/3)*m1+(1/2)*m2+(1/4)*m3
//	Create an array to store Multiple students.
//	1. Display All Student
//	2. Search by id
//	3. Search by name
//	4. calculate GPA of a student
//	5. Exit
private int sid;
private String name;
private float m1;
private float m2;
private float m3;
private float gpa;
private Date jdt;
public Student() {
	super();
	// TODO Auto-generated constructor stub
}
public Student(int sid, String name, float m1, float m2, float m3, float gpa, Date jdt) {
	super();
	this.sid = sid;
	this.name = name;
	this.m1 = m1;
	this.m2 = m2;
	this.m3 = m3;
	this.gpa = gpa;
	this.jdt = jdt;
}
public int getSid() {
	return sid;
}
public void setSid(int sid) {
	this.sid = sid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public float getM1() {
	return m1;
}
public void setM1(float m1) {
	this.m1 = m1;
}
public float getM2() {
	return m2;
}
public void setM2(float m2) {
	this.m2 = m2;
}
public float getM3() {
	return m3;
}
public void setM3(float m3) {
	this.m3 = m3;
}
public float getGpa() {
	return gpa;
}
public void setGpa(float gpa) {
	this.gpa = gpa;
}
public Date getJdt() {
	return jdt;
}
public void setJdt(Date jdt) {
	this.jdt = jdt;
}
@Override
public String toString() {
	SimpleDateFormat sim=new SimpleDateFormat("dd/MM/yyyy");
	String str=sim.format(jdt);
	return "Student [sid=" + sid + ", name=" + name + ", m1=" + m1 + ", m2=" + m2 + ", m3=" + m3 + ", gpa=" + gpa
			+ ", jdt=" + jdt + "]";
}
}