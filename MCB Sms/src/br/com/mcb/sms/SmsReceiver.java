package br.com.mcb.sms;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.widget.Toast;
import br.com.mcb.sms.model.Cliente;
import br.com.mcb.sms.model.Sms;
import br.com.mcb.sms.service.Contacts;
import br.com.mcb.sms.service.DaoCliente;
import br.com.mcb.sms.service.DaoSMS;
import br.com.mcb.sms.view.MainActivity;

public class SmsReceiver extends BroadcastReceiver {

	private Sms sms;
	private Context context;
	private Intent intent;
	private Bundle bundle;
	private Object[] pdus;
	private SmsMessage[] msgs;

	@Override
	public void onReceive(Context context, Intent intent) {
		try {
			this.context = context;
			this.intent = intent;

			if (hasExtras()) {
				createListSMS();
				fillListSMS();
				saveListSMS();
				callNotification();
			}

		} catch (Exception e) {
			Toast.makeText(context, e.getMessage(), Toast.LENGTH_LONG).show();
		}
	}

	private void fillListSMS() {
		for (int i = 0; i < msgs.length; i++) {
			msgs[i] = SmsMessage.createFromPdu((byte[]) pdus[i]);
		}
	}

	private void saveListSMS() {
		for (SmsMessage msg : msgs) {
			String telefone = msg.getOriginatingAddress();
			String mensagem = msg.getMessageBody().toString();

			sms = new Sms();
			sms.setMensagem(mensagem);
			DaoCliente daoCliente = new DaoCliente(context);
			Cliente cliente = daoCliente.getCliente(telefone);

			if (cliente == null) {
				String nomeContato = Contacts.getNomeContato(context, telefone);

				cliente = new Cliente();
				cliente.setNome(nomeContato);
				cliente.setCelular(telefone);

				daoCliente.saveCliente(cliente);
				cliente = daoCliente.getCliente(telefone);
			}

			sms.setCliente(cliente);

			if (cliente != null) {
				DaoSMS daoSMS = new DaoSMS(context);
				daoSMS.saveSms(sms);
			}
		}
	}

	private void createListSMS() {
		pdus = (Object[]) bundle.get("pdus");
		msgs = new SmsMessage[pdus.length];
	}

	private boolean hasExtras() {
		bundle = intent.getExtras();
		return (bundle != null);
	}

	private void callNotification() {

		for (SmsMessage msg : msgs) {
			SmsNotification notification = new SmsNotification(context);
			notification.createNotification(MainActivity.class,
					msg.getDisplayOriginatingAddress(), msg.getMessageBody());

		}

	}

}
