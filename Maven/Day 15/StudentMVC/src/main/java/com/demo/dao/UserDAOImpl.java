package com.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.beans.MyUSer;
import com.demo.beans.User;

@Repository
public class UserDAOImpl implements UserDAO {

	@Autowired
	JdbcTemplate jdbctemplate;
	public User validateuser(String uname, String pass) {
		User u1 = jdbctemplate.queryForObject("select * from user1 where uname=? and pass=?", new Object[] {uname,pass},BeanPropertyRowMapper.newInstance(User.class));
		System.out.println(u1);
		return u1;
	}

}
