package br.com.TestesWidgets;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.CheckBox;

public class SistemaDeCompras extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.sistema_compras);
		
		final CheckBox ckArroz = (CheckBox) findViewById(R.id.sc_ck_arroz);
		final CheckBox ckCarne = (CheckBox) findViewById(R.id.sc_ck_carne);
		final CheckBox ckFeijao = (CheckBox) findViewById(R.id.sc_ck_feijao);
		final CheckBox ckLeite = (CheckBox) findViewById(R.id.sc_ck_leite);
		Button btTotal = (Button) findViewById(R.id.sc_bt_total);
		
		btTotal.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				double total = 0;
				
				if (ckArroz.isChecked())
					total += 2.69;
				if (ckLeite.isChecked())
					total += 5.00;
				if (ckCarne.isChecked())
					total += 9.70;
				if (ckFeijao.isChecked())
					total += 2.30;
				
				AlertDialog.Builder msg = new AlertDialog.Builder(SistemaDeCompras.this);
				msg.setTitle("Aviso");
				msg.setMessage("Total das compras: " + String.valueOf(total));
				msg.setNeutralButton("Comprar", new DialogInterface.OnClickListener() {
					
					@Override
					public void onClick(DialogInterface dialog, int which) {
						setResult(RESULT_OK);
						finish();
					}
				});
				msg.show();
			}
		});
		
	}

}
