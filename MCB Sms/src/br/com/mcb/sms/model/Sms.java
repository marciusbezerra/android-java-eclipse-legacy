package br.com.mcb.sms.model;

import java.io.Serializable;

public class Sms implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private int codigo;
	private String mensagem;
	private Cliente cliente;
	
	public Sms() {
		this.codigo = 0;
		this.mensagem = "";
		this.cliente = new Cliente();
	}

	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public String getMensagem() {
		return mensagem;
	}
	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}	
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
}
