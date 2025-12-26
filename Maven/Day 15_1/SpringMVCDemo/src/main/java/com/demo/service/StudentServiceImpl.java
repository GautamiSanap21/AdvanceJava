package com.demo.service;

import java.util.List;

import com.demo.beans.Student;
import com.demo.dao.StudentDao;

public class StudentServiceImpl implements StudentService{
	StudentDao sdao;
	
	public List<Student> getAllStudents() {
		return sdao.findAllStudents();
	}

	public boolean addstudent(Student s) {
		return sdao.save(s);
	}

	public Student getById(int studid) {
		return sdao.findById(studid);
	}

	public boolean updatestudent(Student s) {
		return sdao.modifyStudent(s);
	}

	public boolean deleteById(int studid) {
		return sdao.removeById(studid);
	}

}
