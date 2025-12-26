package com.demo.controller;
import com.demo.beans.User;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.demo.service.UserService;

@Controller
public class UserController {
	@Autowired
	UserService uservice;
	
	@GetMapping("/")
	public String homepage() {
		return "index";
		
	}
	@GetMapping("/login")
	public String loginpage() {
		return "login";
		
	}
	@GetMapping("/login/validateuser")
	public ModelAndView validateuser(HttpSession session, @RequestParam("uname") String uname, @RequestParam("pass") String pass ) {
		User u = uservice.validateuser(uname, pass);
		if(u!=null) {
			   session.setAttribute("user", u);
			   return new ModelAndView("redirect:/login/validateuser");
			   
			  // return new ModelAndView("showproduct","message","show products");
		   }else {
			   return new ModelAndView("/login","message","invalid credentials");
		   }
	}

}
