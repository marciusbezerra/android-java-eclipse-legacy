package br.com.mcb.sms.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import br.com.mcb.sms.R;
import br.com.mcb.sms.controller.SmsController;
import br.com.mcb.sms.model.Sms;

public class SmsActivity extends Activity {
	private SmsController controller;
	private Intent i;
	
	public TextView txtOc;
	public TextView txtCliente;
	public TextView txtCelular;
	public TextView txtMensagem;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_sms);
		
		controller = new SmsController(this);
		
		findTextViews();
		smsToController();
	}

	private void smsToController() {
		i = getIntent();
		if (i != null) {
			Bundle b = i.getExtras();
			if (b != null) 
				controller.fillScreen((Sms)b.getSerializable("sms"));
		}
	}

	private void findTextViews() {
		this.txtOc = (TextView)findViewById(R.id.activity_oc_txt_oc);
		this.txtCliente = (TextView)findViewById(R.id.activity_oc_txt_cliente);
		this.txtCelular = (TextView)findViewById(R.id.activity_oc_txt_celular);
		this.txtMensagem = (TextView)findViewById(R.id.activity_oc_txt_mensagem);
	}
	
}
