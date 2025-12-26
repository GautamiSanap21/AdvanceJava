package com.demo.dao;

import com.demo.beans.MyUser;

public interface LoginDAO {
	MyUser autheticateUser(String uname, String passwd);
}
