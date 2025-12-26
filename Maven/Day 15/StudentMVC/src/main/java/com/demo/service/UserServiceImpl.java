package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.beans.User;
import com.demo.dao.UserDAO;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserDAO udao;
	
	public User validateuser(String uname, String pass) {
		
		return udao.validateuser(uname, pass);
	}

}
