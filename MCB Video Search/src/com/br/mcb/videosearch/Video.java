package com.br.mcb.videosearch;

public class Video {
	
    public Video() {
		super();
	}
    
	public Video(String title, String link, String description, String pubDate,
			String thumbnail, String swf) {
		super();
		this.title = title;
		this.link = link;
		this.description = description;
		this.pubDate = pubDate;
		this.thumbnail = thumbnail;
		this.swf = swf;
	}
	private String title;
    private String link;
    private String description;
    private String pubDate;
    private String thumbnail;
    private String swf;
    
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getLink() {
		return link;
	}
	public void setLink(String link) {
		this.link = link;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getPubDate() {
		return pubDate;
	}
	public void setPubDate(String pubDate) {
		this.pubDate = pubDate;
	}
	public String getThumbnail() {
		return thumbnail;
	}
	public void setThumbnail(String thumbnail) {
		this.thumbnail = thumbnail;
	}
	public String getSwf() {
		return swf;
	}
	public void setSwf(String swf) {
		this.swf = swf;
	}
}
