package com.demo.dao;

import com.demo.beans.User;

public interface UserDAO {

	User validateuser(String uname, String pass);

}
