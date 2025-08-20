package com.studentmanagementapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main3 {

	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("******** Student Management System ********");
		System.out.println("******** Welcome ********");
		studentList = new ArrayList<Student>();
		Student s1 = new Student("Joy", 23, "S-1");

		s1.enrollCourse("Java");
		s1.enrollCourse("dsa");
		s1.enrollCourse("DevOps");
		s1.enrollCourse("Java");
		s1.enrollCourse("c");

		Student s2 = new Student("Uday", 28, "S-3");
		s2.enrollCourse("DSA");

		Student s3 = new Student("Prameela", 32, "S-8");
		s3.enrollCourse("DevOps");
		
		Student s4 = new Student("Praveen",22, "S-7");
		s4.enrollCourse("DevOps");
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		Student result = findStudentId("S-3");
		System.out.println("Result " + result);
		
		sortByName();

	}

	
	private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());
			
			//overriding
//			public int compare(Student o1, Student o2) {
//				return o1.getName().compareTo(o2.getName());
//			}
//		};
		
		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);
	}

	public static Student findStudentId(String studentId) {
		Student result = null;
		try {
			result = studentList.stream().filter(x-> x.getStudentId().equalsIgnoreCase(studentId)).findFirst().orElseThrow(() -> new RuntimeException("No data found !!"));
		}
		catch(RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found!!");
		}
		return result;	
	}

	public static List<Student> getStudentList() {
		return studentList;
	}

}
