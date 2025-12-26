package com.demo.SpringBootMVCCRUD.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HelloController {
	@GetMapping("/hello")
	public ModelAndView sayHello() {
		String msg = "Hello from controller";
		return new ModelAndView("hello","message",msg);
		
	}

}
