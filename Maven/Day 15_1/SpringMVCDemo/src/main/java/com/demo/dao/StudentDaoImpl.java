package com.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import com.demo.beans.Product;
import com.demo.beans.Student;
import com.demo.beans.Student;

public class StudentDaoImpl implements StudentDao{
	
	@Autowired 
    JdbcTemplate jdbcTemplate;

	public List<Student> findAllStudents() {
		List<Student> slist=jdbcTemplate.query("select * from student", (rs,numrows)->{
			Student s=new Student();
			s.setStudid(rs.getInt(1));
			s.setStudname(rs.getString(2));
			if(rs.getDate(3)==null) {
				s.setDob(null);
			}else {
			    s.setDob(rs.getDate(5).toLocalDate());
			}
			s.setMarks(rs.getInt(4));
			s.setCourseid(rs.getInt(5));
			
			return s;
		});
		return slist;	
	}


	public boolean save(Student s) {
		int n=jdbcTemplate.update("insert into student values(?,?,?,?,?,?)",new Object[] {
				s.getStudid(),s.getStudname(),s.getDob(),s.getMarks(),s.getCourseid()
		});
		return n>0;
	}

	public Student findById(int studid) {
		try {
			Student p=jdbcTemplate.queryForObject("select * from student where studid=?",
					new Object[] {studid},BeanPropertyRowMapper.newInstance(Student.class));
			return p;
			}catch(EmptyResultDataAccessException e) {
				System.out.println(e.getMessage());
				return null;
			}		
	}

	public boolean modifyStudent(Student s) {
		int n=jdbcTemplate.update("update student set studname=?,marks=?,courseid=? where studid=?",new Object[] {
				s.getStudname(),s.getMarks(),s.getCourseid(),s.getStudid()
		});
		return n>0;
	}

	public boolean removeById(int studid) {
		int n=jdbcTemplate.update("delete from  student where pid=?",new Object[] {studid});
		return n>0;	}

}
