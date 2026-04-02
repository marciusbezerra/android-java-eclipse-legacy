package br.com.mcb.taskcounter.models;

import java.sql.Date;

import android.R.bool;

public class Task {
	private int id;
	private int order;
	private String description;
	private Date estimatedTime;
	private Status status;
	private bool diary;
	private bool visible;
	
	public Task(int id, int order, String description, Date estimatedTime,
			Status status, bool diary, bool visible) {
		super();
		this.id = id;
		this.order = order;
		this.description = description;
		this.estimatedTime = estimatedTime;
		this.status = status;
		this.diary = diary;
		this.visible = visible;
	}
	
	public int getId() {
		return id;
	}
	public int getOrder() {
		return order;
	}
	public void setOrder(int order) {
		this.order = order;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Date getEstimatedTime() {
		return estimatedTime;
	}
	public void setEstimatedTime(Date estimatedTime) {
		this.estimatedTime = estimatedTime;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public bool getDiary() {
		return diary;
	}
	public void setDiary(bool diary) {
		this.diary = diary;
	}
	public bool getVisible() {
		return visible;
	}
	public void setVisible(bool visible) {
		this.visible = visible;
	}
}
