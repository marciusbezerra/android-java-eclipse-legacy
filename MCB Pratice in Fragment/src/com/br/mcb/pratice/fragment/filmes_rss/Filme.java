package com.br.mcb.pratice.fragment.filmes_rss;

public class Filme {
	private String titulo;
	private String descricao;
	private String link;
	private String categoria;
	private String sinopse;
	private String data;
	private String imagem;
	
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public String getLink() {
		return link;
	}
	public void setLink(String link) {
		this.link = link;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public String getSinopse() {
		return sinopse;
	}
	public void setSinopse(String sinopse) {
		this.sinopse = sinopse;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getImagem() {
		return this.imagem;
	}
	public void setImagem(String imagem) {
		this.imagem = imagem;
	}
}
