package br.com.mcb.taskcounter.models;

public class Status {
	private String id;
	private int icon;
	private String descricao;
	
	public Status(String id, int icon, String descricao) {
		super();
		this.id = id;
		this.icon = icon;
		this.descricao = descricao;
	}
	
	@Override
	public String toString() {
		return descricao;
	}

	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public int getIcon() {
		return icon;
	}
	public void setIcon(int icon) {
		this.icon = icon;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
}
