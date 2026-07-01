package com.sabanciuniv.model;

import java.time.LocalDateTime;

public class Notification {

	private String text;
	private LocalDateTime responseDate;
	
	public Notification() {
		// TODO Auto-generated constructor stub
	}

	public Notification(String text, LocalDateTime responseDate) {
		super();
		this.text = text;
		this.responseDate = responseDate;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public LocalDateTime getResponseDate() {
		return responseDate;
	}

	public void setResponseDate(LocalDateTime responseDate) {
		this.responseDate = responseDate;
	}

	@Override
	public String toString() {
		return "Notification [text=" + text + ", responseDate=" + responseDate + "]";
	}
	
}
