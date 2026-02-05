package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.bean.BatchBean;
import com.dao.BatchDao;


@Controller
public class BatchController {

	@Autowired
	BatchDao batchDao;
	
	@GetMapping("/newbatch")
	public String newbatch() {
		return "NewBatch";
	}
	
	@PostMapping("/batchuser")
	public String batchuser(@Validated BatchBean batchbean,BindingResult result,Model model) {
		
		System.out.println(batchbean.getBatchName());
		System.out.println(batchbean.getSubject());
		System.out.println(batchbean.getFacultyName());
		System.out.println(batchbean.getTotalHours());
	
		if(result.hasErrors()) {
			model.addAttribute("result",result);
			return "NewBatch";
		}else {
			
			batchDao.addBatch(batchbean);
			model.addAttribute("batch", batchbean);
			return"ListBatch";
		}
		
	}
	
}
