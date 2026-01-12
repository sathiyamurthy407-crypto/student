package com.StudentResults.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.StudentResultsEntity.StudentResultsEntity;

public interface StudentResultsRepository extends JpaRepository <StudentResultsEntity,Integer> {
	@Query(value="Select s from StudentResultsdb.studentresults  s WHERE s.age=:age",nativeQuery=true)
		public String getagedetail(@Param("age")StudentResultsEntity y);	
	}

