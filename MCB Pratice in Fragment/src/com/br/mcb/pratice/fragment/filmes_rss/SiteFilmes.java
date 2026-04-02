package com.br.mcb.pratice.fragment.filmes_rss;

public class SiteFilmes {
	
	private String titulo;
	private String urlRss;

	public SiteFilmes(String titulo, String urlRss) {
		super();
		this.titulo = titulo;
		this.urlRss = urlRss;
	}
	
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getUrlRss() {
		return urlRss;
	}
	public void setUrlRss(String urlRss) {
		this.urlRss = urlRss;
	}
	
	
}
