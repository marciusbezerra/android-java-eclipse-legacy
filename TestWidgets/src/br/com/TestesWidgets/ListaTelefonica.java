package br.com.TestesWidgets;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class ListaTelefonica extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.lista_contatos);
		
		final String[] contatos = new String[] 
				{"Marcius Bezerra", "Rafael Nunes", "Alan Almeida", "Tomaz"};		
		
		final ListView lista = (ListView)findViewById(R.id.lt_ls_contatos);
		ArrayAdapter<String> adapter = new ArrayAdapter<String>(
				ListaTelefonica.this, android.R.layout.simple_list_item_1, contatos);
		lista.setAdapter(adapter);
		
		lista.setOnItemClickListener(new OnItemClickListener() {

			@Override
			public void onItemClick(AdapterView<?> arg0, View arg1, int arg2,
					long arg3) {
				if (arg2 >= 0) {
					AlertDialog.Builder msg = new AlertDialog.Builder(ListaTelefonica.this);
					msg.setTitle("Contato selecionado");
					msg.setMessage(lista.getItemAtPosition(arg2).toString());
					msg.setNeutralButton("OK", null);
					msg.show();
				}
			}
		});
	}

}
