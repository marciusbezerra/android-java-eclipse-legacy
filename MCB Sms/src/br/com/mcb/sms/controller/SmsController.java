package br.com.mcb.sms.controller;

import br.com.mcb.sms.model.Sms;
import br.com.mcb.sms.view.SmsActivity;

public class SmsController {
	
	private SmsActivity view;
	
	public SmsController(SmsActivity view) {
		this.view = view;
	}
	
	public void fillScreen(Sms sms) {
		view.txtOc.setText(Integer.toString(sms.getCodigo()));
		view.txtCliente.setText(sms.getCliente().getNome());
		view.txtCelular.setText(sms.getCliente().getCelular());
		view.txtMensagem.setText(sms.getMensagem());
	}

}
