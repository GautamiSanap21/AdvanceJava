package com.demo.SpringBootMVCCRUD.controller;

import java.util.List;

import org.eclipse.tags.shaded.org.apache.bcel.generic.NEW;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.demo.SpringBootMVCCRUD.beans.Product;
import com.demo.SpringBootMVCCRUD.service.ProductService;

@Controller
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductService pservice;
	
	@GetMapping("/getproducts")
	public ModelAndView getAllProducts() {
		List<Product> plist = pservice.getAllProducts();
		return new ModelAndView("showproduct","plist",plist);
	}
	
	
	@GetMapping("/addproduct")
	public String showaddproductform(Model m) {
		m.addAttribute("product", new Product());
		return "insertproduct";
	}
	
	@PostMapping("/insertproduct")
	public ModelAndView insertproduct(@ModelAttribute Product product){
		pservice.addnewproduct(product);
		return new ModelAndView("redirect:/product/getproducts");
	}
	
	@GetMapping("/editproduct/{pid}")
	public ModelAndView editproduct(@PathVariable int pid) {
		Product p = pservice.getById(pid);
		if(p!=null) {
			return new ModelAndView("editproduct","prod",p);
		}else {
			return new ModelAndView("redirect:/product/getproducts");
		}
	}
	
	@PostMapping("/updateproduct")
	public ModelAndView updateproduct(@ModelAttribute Product prod) {
		pservice.updateproduct(prod);
		return new ModelAndView("redirect:/product/getproducts");
	}

	@GetMapping("/deleteproduct/{pid}")
	public ModelAndView deleteproduct(@PathVariable int pid) {
		pservice.deleteproduct(pid);
		return new ModelAndView("redirect:/product/getproducts");
	}
}
