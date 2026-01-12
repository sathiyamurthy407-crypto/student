package com.StudentResults.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentResults.Dao.StudentResultsDao;
import com.StudentResultsEntity.StudentResultsEntity;
import com.exception.AgeNotFoundException;
@Service
public class StudentResultsService {
	@Autowired
	StudentResultsDao sd;
	public String poststu(List<StudentResultsEntity> e) {
		return sd.poststu(e);
	}
	public List<StudentResultsEntity> getstu() {
		return sd.getstu();
	}
	public String updatestu(StudentResultsEntity e,Integer a) {
		return sd.updatestu(e,a);
	}
	public String getagedetail(StudentResultsEntity a) throws AgeNotFoundException {
		
		if(a.getAge()<18) {
			throw new AgeNotFoundException("not eligible");
		}
		else {
			return sd.getagedetail(a);
		}
		
	}

}
