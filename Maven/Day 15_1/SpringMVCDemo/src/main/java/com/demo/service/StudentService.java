package com.demo.service;

import java.util.List;

import com.demo.beans.Student;

public interface StudentService {

	List<Student> getAllStudents();

	boolean addstudent(Student s);

	Student getById(int studid);

	boolean updatestudent(Student s);

	boolean deleteById(int studid);

}
