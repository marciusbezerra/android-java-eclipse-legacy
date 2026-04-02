package br.com.TestesWidgets;

import android.R.integer;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

public class AtualizaInterfaceHandler extends Activity {
	
	public class ThreadProcessamento extends Thread {

		private Handler handler;
		
		public ThreadProcessamento(Handler handler) {
			this.handler = handler;
		}
		
		@Override
		public void run() {
			for (int i = 0; i <= 10; i++) {
				Message message = new Message();
				
				message.what = 1;
				
				message.obj = i;
				
				handler.sendMessage(message);
				
				try {
					Thread.sleep(1000);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			Message message = new Message();
			message.what = 2;
			handler.sendMessage(message);
		}
		
	}
	
	TextView textView;
	RatingBar ratingBar;
	ProgressBar progressBar;
	private Handler handler;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.atualiza_interface_handle);
		
		textView = (TextView) findViewById(R.id.aih_txt_status);
		ratingBar = (RatingBar) findViewById(R.id.aih_rb_cotacao);
		progressBar = (ProgressBar) findViewById(R.id.aih_pb_progresso);
		
		handler = new Handler() {

			@Override
			public void handleMessage(Message msg) {
				atualizaIU(msg);
			}
		};
		
		ThreadProcessamento processamento = new ThreadProcessamento(handler);
		processamento.start();
	}
	
	private void atualizaIU(Message msg) {
		if (msg.what == 1) {
			
			int pos = ((Integer)msg.obj).intValue();
			
			if (pos < 10)
				textView.setText("Processando " + (pos * 10) + "%...");
			else
				textView.setText("Concluindo...");
			
			ratingBar.setProgress(pos);
			progressBar.setProgress(pos);

			
		} else if (msg.what == 2) {
			Toast.makeText(AtualizaInterfaceHandler.this, "Processamento concluído!", Toast.LENGTH_LONG).show();
			this.finish();
		}
	}

}
