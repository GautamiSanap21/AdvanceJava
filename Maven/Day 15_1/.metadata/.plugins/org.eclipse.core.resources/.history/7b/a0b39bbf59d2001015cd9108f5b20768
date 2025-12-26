package com.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import com.demo.beans.User;

public class LoginDaoImpl implements LoginDao{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public User authenticateUser(String uname, String pass) {
		try {
			User u = jdbcTemplate.queryForObject("select * from user1 where uname=? and pass=?", new Object[] {uname,pass},BeanPropertyRowMapper.newInstance(User.class));
			System.out.println(u);
			return u;
		} catch (EmptyResultDataAccessException e) {
			System.out.println("User not found");
			return null;
		}
		
	}

}
