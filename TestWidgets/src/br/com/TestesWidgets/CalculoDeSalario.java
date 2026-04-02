package br.com.TestesWidgets;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;

public class CalculoDeSalario extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.calculo_salario);
		
		Button btCalcular = (Button)findViewById(R.id.cs_bt_calcular);
		final Spinner spSalarios = (Spinner)findViewById(R.id.cs_sp_salario); 
		final RadioGroup rg = (RadioGroup)findViewById(R.id.cs_rg_percentual);
		
		final String[] salarios = new String[] {"1500.00", "2000.00", "2500.00"}; 
		
		ArrayAdapter<String> aSalarios = new ArrayAdapter<String>(CalculoDeSalario.this, 
				android.R.layout.simple_spinner_dropdown_item, 
				salarios);
		
		spSalarios.setAdapter(aSalarios);		
		
		btCalcular.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {

				double novoSalario = 0;
				double salarioAtual = 0;
				
				switch (spSalarios.getSelectedItemPosition()) {
				case 0:
					salarioAtual = 1500.00;
					break;
				case 1:
					salarioAtual = 2000.00;
					break;
				case 2:
					salarioAtual = 2500.00;
					break;					
				default:
					break;
				}
				
				int op = rg.getCheckedRadioButtonId();				
				
				switch (op) {
				case R.id.cs_rb_40:
					novoSalario = salarioAtual + (salarioAtual * 0.40);
					break;
				case R.id.cs_rb_45:
					novoSalario = salarioAtual + (salarioAtual * 0.45);
					break;
				case R.id.cs_rb_50:
					novoSalario = salarioAtual + (salarioAtual * 0.50);
					break;
				}
				
				AlertDialog.Builder msg = new AlertDialog.Builder(CalculoDeSalario.this);
				msg.setTitle("Novo Salário");
				msg.setMessage("O novo salário será: " + String.valueOf(novoSalario));
				msg.setNeutralButton("OK", null);
				msg.show();
			}
		});
	}

}
