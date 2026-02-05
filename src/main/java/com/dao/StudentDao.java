package com.dao;

import java.sql.JDBCType;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.bean.StudentBean;

@Repository
public class StudentDao {

	@Autowired
	JdbcTemplate stmt;
	
	public void addStudent(StudentBean studentBean) {
		stmt.update("insert into students(firstname,email,password,gender,address,hobby,city,pincode) values(?,?,?,?,?,?,?,?)",
		studentBean.getFirstName(),studentBean.getEmail(),studentBean.getPassword(),studentBean.getGender(),studentBean.getAddress(),
		studentBean.getHobby(),studentBean.getCity(),studentBean.getPincode());
	}
	
	public List<StudentBean> getAllstudent(){
		return stmt.query("select * from students",new BeanPropertyRowMapper<>(StudentBean.class));
	}
	
	
	public void deleteStudent(Integer studentId) {
		stmt.update("delete from students where studentId = ?",studentId);
	}
}
