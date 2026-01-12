package com.StudentResults.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.StudentResults.Service.StudentResultsService;
import com.StudentResultsEntity.StudentResultsEntity;
import com.exception.AgeNotFoundException;

@RestController
@RequestMapping(value="/stu/res")
public class StudentResultsController {
	@Autowired
	StudentResultsService ss;
	@PostMapping (value="/poststu")
	public String poststu(@RequestBody List<StudentResultsEntity> e) {
		return ss.poststu(e);
	}
	@GetMapping(value="/getstu")
	public List<StudentResultsEntity> getstu() {
		return ss.getstu();
	}
	@PutMapping (value="/updatestu/{a}")
	public String updatestu(@RequestBody StudentResultsEntity e,@PathVariable Integer a) {
		return ss.updatestu(e,a);
	}
	@PostMapping(value="/ageexcep")
	public String  getagedetail (@RequestBody StudentResultsEntity a) throws AgeNotFoundException  {
		
		return ss.getagedetail(a);
}
}
