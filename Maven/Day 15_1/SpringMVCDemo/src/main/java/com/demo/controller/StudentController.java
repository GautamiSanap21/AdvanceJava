package com.demo.controller;

import java.time.LocalDate;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.demo.beans.User;
import com.demo.beans.Student;
import com.demo.service.StudentService;

@Controller
@RequestMapping("/student")
public class StudentController {
	@Autowired
	StudentService sservice;
	
	@GetMapping("/showstudent")
	public ModelAndView getAllProducts(HttpSession session) {
		User user=(User)session.getAttribute("user");
		if(user!=null && user.getRole().equals("user")) {
			List<Student> slist=sservice.getAllStudents();
			return new ModelAndView("showstudent","slist",slist);
		}else {
			 //return new ModelAndView("redirect:/login/loginuser")
			 return new ModelAndView("loginpage","message","pls provide credentials");
		}
		
	}
	
	@GetMapping("/addstudent")
	public String showproductform(Model myModel) {
		myModel.addAttribute("s1",new Student());
		return "insertstudent";
		
	}
	
	@PostMapping("/addStudent")
	public ModelAndView insertProduct(@ModelAttribute Student s) {
		System.out.println(s);
		boolean status=sservice.addstudent(s);
		return new ModelAndView("redirect:/student/showstudent");
	}
	
	@GetMapping("/editstudent/{studid}")  
	public ModelAndView editStudent(@PathVariable("studid") int studid) {
		Student s = sservice.getById(studid);
		if(s!=null) {
			return new ModelAndView("editstudent","stud",s);
		}else {
			return new ModelAndView("redirect:/student/showstudent");
		}
		
	}
	
	@PostMapping("/updateStudent")
	public ModelAndView updateProduct(@ModelAttribute Student s) {
		System.out.println(s);
		boolean status=sservice.updatestudent(s);
		return new ModelAndView("redirect:/product/showproduct");
	}
	
	@GetMapping("/deletestudent/{studid}")
	public ModelAndView deleteStudent(@PathVariable int studid) {
		boolean status=sservice.deleteById(studid);
		return new ModelAndView("redirect:/student/showstudent");
	}
	

}
