package com.demo.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.demo.beans.User;
import com.demo.service.LoginService;

@Controller
public class LoginController {
	
	@Autowired
	LoginService lservice;
	
	@GetMapping("/")
		public String home() {
			return "index";
		}
	
	@GetMapping("/loginuser")
	public String showLoginPage() {
		return "loginpage";
	}
	
	@PostMapping("validateUser")
	public ModelAndView validateUser(HttpSession session,@RequestParam("uname") String uname,@RequestParam("pass") String pass) {
		User u = lservice.validateUser(uname,pass);
		if(u != null ) {
			session.setAttribute("user", u);
			return new ModelAndView("redirect:/product/showroduct");
		}else {
			String msg = "Invalid Credentials";
			return new ModelAndView("loginpage","message",msg);
		}
		
	}
}
