package com.studentmanagementapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {

	private static List<Student> studentList;
	private static Scanner scanner;

	public static void main(String[] args) {
		System.out.println("******** Student Management System ********");
		
		studentList = new ArrayList<Student>();
		scanner = new Scanner(System.in);
		
		while(true) {
			System.out.println("******** Welcome ********");
		System.out.println(" Select an Option");
		System.out.println(" 1. Register a Student");
		System.out.println(" 2. Find student with Student Id");
		System.out.println(" 3. List all student Information ");
		System.out.println(" 4. List student Information in Sorted order ");
		System.out.println(" 5. Exit");

		int option = scanner.nextInt();

		switch (option) {
		case 1:
			enrollStudent(scanner);
			break;

		case 2:
			findStudentById(scanner);
			break;
		case 3:
			printAllStudentData();
			break;
		case 4:
			sortByName();
			break;
		case 5:
			exit();
			break;

		default:
			System.out.println(" Invalidoption Selected!.. Enter between 1 to 5 ");
		}
	}
	}
	private static void exit() {
		System.out.println(" Good Bye!!!!!!!!");
		System.exit(0);

	}

	private static void printAllStudentData() {
		System.out.println(" Printing all student Data");
		for(Student student : studentList) {
			student.printStudentInfo();
		}
		System.out.println("--------------********---------------");

	}

	private static void findStudentById(Scanner scanner2) {
		Student studentFound = null;
		System.out.println(" Enter the Student Id");
		String studentId = scanner2.next();
		try {
			System.out.println("******** Welcome ********");	studentFound = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No data found !!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found!!");
		}
		studentFound.printStudentInfo();
	}

	private static void enrollStudent(Scanner scanner2) {
		System.out.println(" Enter the Student Name ");
		String studentName = scanner2.next();

		System.out.println(" Enter the Student Age ");
		int studentAge = scanner2.nextInt();

		System.out.println(" Enter the Student Id ");
		String studentId = scanner2.next();

		Student newStudent = new Student(studentName, studentAge, studentId);
		studentList.add(newStudent);
		while(true) {
		System.out.println(" Enter the course to be enrolled!... Type done to exit");
		
		String courseName = scanner2.next();
		
		if(courseName.equalsIgnoreCase("done")) {
			break;
		}
		newStudent.enrollCourse(courseName);
			}	
		newStudent.printStudentInfo();
	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());
        Collections.sort(studentList, studentNameComparator);
        printAllStudentData();
        

	
	}

	public static Student findStudentId(String studentId) {
		Student result = null;
		try {
			System.out.println("******** Welcome ********");	result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No data found !!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found!!");
		}
		return result;
	}

	public static List<Student> getStudentList() {
		return studentList;
	}

}
