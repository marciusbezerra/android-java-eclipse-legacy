package br.com.mcb.mcbserviceapplication.model;

import java.util.Date;

public class InfoReceived {
	private int id;
	private Date received;
	private String content;
	private Boolean sent; 
	
	public InfoReceived(Date received, String content, Boolean sent) {
		super();
		this.received = received;
		this.content = content;
		this.sent = sent;
	}
	
	public InfoReceived() {
		super();
	}

	public int getId() {
		return id;
	}

	public Date getReceived() {
		return received;
	}

	public String getContent() {
		return content;
	}

	public Boolean getSent() {
		return sent;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setReceived(Date received) {
		this.received = received;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public void setSent(Boolean sent) {
		this.sent = sent;
	}
	
	@Override
	public String toString() {
		return "InfoReceived [id=" + id + ", received=" + received + ", content=" + content
                + "]";
	}
}
