package br.com.TestesWidgets;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;

public class SomaNumeros extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.soma_numeros);
		
		final EditText txNum1 = (EditText)findViewById(R.id.SomaNumero1);
		final EditText txNum2 = (EditText)findViewById(R.id.SomaNumero2);
		Button btSomar = (Button)findViewById(R.id.btSomar);
		Button btVoltar = (Button)findViewById(R.id.btSomaVoltar);
		
		btSomar.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				double num1 = Double.parseDouble(txNum1.getText().toString());
				double num2 = Double.parseDouble(txNum2.getText().toString());
				double resultado = num1 + num2;
				
				AlertDialog.Builder dialogo = new AlertDialog.Builder(SomaNumeros.this);
				dialogo.setTitle("Resultado");
				dialogo.setMessage("Soma: " + resultado);
				dialogo.setNeutralButton("OK", null);
				dialogo.show();
			}
		});
		
		btVoltar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				setResult(RESULT_OK);
				finish();
			}
		});
	}

}
