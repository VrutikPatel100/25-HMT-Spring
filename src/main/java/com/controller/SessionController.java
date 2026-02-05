package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.bean.UserBean;

@Controller
public class SessionController {

	@GetMapping("/Signup")
	public String Signup()
	{
		return "Signup";
	}
	
	@PostMapping("/saveuser")
	public String saveUser(UserBean userbean,Model model){
		System.out.println(userbean.getFirstName());
		System.out.println(userbean.getLastName());
		System.out.println(userbean.getEmail());
		System.out.println(userbean.getPassword());
		System.out.println(userbean.getConformPassword());
		
//		System.out.println(login);
		model.addAttribute("user",userbean);
		
		return "Login";
	}
}
