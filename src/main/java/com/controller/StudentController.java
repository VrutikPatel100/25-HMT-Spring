package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.bean.StudentBean;
import com.dao.StudentDao;

@Controller
public class StudentController {

	@Autowired
	StudentDao studentDao;
	
	
	@GetMapping("/student")
	public String student() {
		return"Student";
	}
	
	
	@PostMapping("/Studentinfo")
	public String studentInfo(@Validated StudentBean studentBean,BindingResult result,Model model) {
		
		
		System.out.println("FIRST NAME:-"+studentBean.getFirstName());
		System.out.println("EMAIL:-"+studentBean.getEmail());
		System.out.println("PASSWORD:-"+studentBean.getPassword());
		System.out.println("GENDER:-"+studentBean.getGender());
		System.out.println("ADDRESS:-"+studentBean.getAddress());
		System.out.println("HOBBY:-"+studentBean.getHobby());
		System.out.println("CITY:-"+studentBean.getCity());
		System.out.println("PINCODE:-"+studentBean.getPincode());
		
		if(result.hasErrors()) {
			model.addAttribute("result",result);
			return"Student";
		}else {
			
			studentDao.addStudent(studentBean);
			model.addAttribute("studentBean",studentBean);
			return"redirect:/studentInfo";
		}
	}
	
	
	@GetMapping("studentInfo")
	public String studentInfo(Model model) {
		
		List<StudentBean> allStudent = studentDao.getAllstudent();
		
		model.addAttribute("allStudent",allStudent);
		
		return"StudentInfo";
	}
	
	
	
	@GetMapping("/deleteStudent")
	public String deleteStudent(Integer studentId) {
		studentDao.deleteStudent(studentId);
		return "redirect:/studentInfo";
	}
	
	

}
