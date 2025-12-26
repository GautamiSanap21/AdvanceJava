package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.beans.MyUser;
import com.demo.dao.LoginDAO;

@Service
public class LoginServiceImpl implements LoginService{
	  @Autowired
	  LoginDAO ldao;
	
	public MyUser validateUser(String uname, String passwd) {
		return ldao.autheticateUser(uname,passwd);
	}

}
