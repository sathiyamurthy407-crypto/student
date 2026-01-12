package com.StudentResults.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.StudentResults.Repository.StudentResultsRepository;
import com.StudentResultsEntity.StudentResultsEntity;

@Repository
public class StudentResultsDao {
	@Autowired
	StudentResultsRepository sr;
	public String poststu(List<StudentResultsEntity> e) {
		 sr.saveAll(e);
		 return "saved successfully";

}
	public List<StudentResultsEntity> getstu() {
		return sr.findAll();
}
	public String updatestu(StudentResultsEntity e,Integer a) {
		StudentResultsEntity x=sr.findById(a).get();
		x.setName(e.getName());
		x.setRollnumber(e.getRollnumber());
		x.setGender(e.getGender());
		x.setAge(e.getAge());
		x.setCourse(e.getCourse());
		x.setAttendence(e.getAttendence());
		sr.save(x);
		return "update successfully";
	}
	public String  getagedetail(StudentResultsEntity a)
	{
		 sr.save(a);
		 return "save successfully";
		
	}
}
