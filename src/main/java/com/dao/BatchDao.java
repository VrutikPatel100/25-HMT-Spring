package com.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.bean.BatchBean;

@Repository
public class BatchDao {

	
	@Autowired
	JdbcTemplate stmt;
	
	public void addBatch(BatchBean batchBean) {
		stmt.update(
				"insert into newbatch(batchname,subject,facultyname,totalhours) values(?,?,?,?)",			
				batchBean.getBatchName(),batchBean.getSubject(),batchBean.getFacultyName(),batchBean.getTotalHours()
				
				);	
	}
}
