package com.br.mcb.pratice.fragment.webservice.xml;

public class FlickrImagem {

	private String id;
	private String title;
	private String secret;
	private String server;
	private String farm;

	public String getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getSecret() {
		return secret;
	}

	public String getServer() {
		return server;
	}

	public String getFarm() {
		return farm;
	}

	public String getUrlMedium() {
		return "http://farm" + farm + ".static.flickr.com/" + server + "/" + id
				+ "_" + secret + ".jpg";
	}
	
	public String getUrlThumbnail() {
		return "http://farm" + farm + ".static.flickr.com/" + server + "/" + id
				+ "_" + secret + "_t.jpg";
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setSecret(String secret) {
		this.secret = secret;
	}

	public void setServer(String server) {
		this.server = server;
	}

	public void setFarm(String farm) {
		this.farm = farm;
	}
}
