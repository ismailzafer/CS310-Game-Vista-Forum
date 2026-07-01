package com.sabanciuniv.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Reply {
	
	@Id
	private String id;
	private String postId;
	private String reply;
	private String userName;
	private LocalDateTime time;
	
	public Reply() {
		// TODO Auto-generated constructor stub
	}

	public Reply(String postId, String reply, String userName) {
		super();
		this.postId = postId;
		this.reply = reply;
		this.userName = userName;
		
	}



	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPostId() {
		return postId;
	}

	public void setPostId(String postId) {
		this.postId = postId;
	}

	public String getReply() {
		return reply;
	}

	public void setReply(String reply) {
		this.reply = reply;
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
		return "Answer [postId=" + postId + ", reply=" + reply + ", userName=" + userName + ", time=" + time
				+ "]";
	}

	
	
}
