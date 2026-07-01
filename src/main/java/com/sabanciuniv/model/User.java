package com.sabanciuniv.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document
public class User {
	
	@Id
	private String id;
	private String level;
	private String userName;
	private String password;
	private String email;
	private String gender;
	
	
	//default constructor
	public User() {
		// TODO Auto-generated constructor stub
	}

	

	public User( String userName,String level, String password, String email, String gender) {
		super();
		this.level = level;
		this.userName = userName;
		this.password = password;
		this.email = email;
		this.gender = gender;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}


	public String getLevel() {
		return level;
	}


	public void setLevel(String level) {
		this.level = level;
	}


	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}



	@Override
	public String toString() {
		return "User [level=" + level + ", userName=" + userName + ", password=" + password + ", email=" + email
				+ ", gender=" + gender + "]";
	}
	

	
	
	
}
