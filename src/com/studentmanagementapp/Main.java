package com.studentmanagementapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("******** Student Management System ********");
		System.out.println("******** Welcome ********");

		Student s1 = new Student("Joy", 23, "S-1");
//		System.out.println(s1);
		s1.enrollCourse("Java");
		s1.enrollCourse("dsa");
		s1.enrollCourse("DevOps");
		s1.enrollCourse("Java");
		s1.enrollCourse("c");
		s1.printStudentInfo();

		Student s2 = new Student("Uday", 28, "S-3");
		s2.enrollCourse("DSA");
		s2.printStudentInfo();

		Student s3 = new Student("Prameela", 32, "S-8");
		s3.enrollCourse("DevOps");
		s3.printStudentInfo();
	}

}
