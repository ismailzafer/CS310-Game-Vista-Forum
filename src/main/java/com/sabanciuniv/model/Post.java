package com.sabanciuniv.model;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;


@Document
public class Post {

	@Id
	private String id;
	private String game;
	private String level;
	private String post;
	private String userName;
	private LocalDateTime time;
	
	//default constructor
	public Post() {
		// TODO Auto-generated constructor stub
	}
	//parametric constructor

	public Post(String id, String game, String level, String post, String userName, LocalDateTime time) {
		super();
		this.id = id;
		this.game = game;
		this.level = level;
		this.post = post;
		this.userName = userName;
		this.time = time;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getGame() {
		return game;
	}

	public void setGame(String game) {
		this.game = game;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public String getPost() {
		return post;
	}

	public void setPost(String post) {
		this.post = post;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public LocalDateTime getTime() {
		return time;
	}

	public void setTime(LocalDateTime time) {
		this.time = time;
	}

	
	@Override
	public String toString() {
		return "Question [id=" + id + ", game=" + game + ", level=" + level + ", post=" + post + ", userName="
				+ userName + ", time=" + time + "]";
	}

	
	
	
	
	
}
