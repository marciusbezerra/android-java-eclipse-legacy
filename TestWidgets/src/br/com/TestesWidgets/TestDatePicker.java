package br.com.TestesWidgets;

import br.com.TestesWidgets.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;


public class TestDatePicker extends Activity {

	DatePicker dtp;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.test_date_picker);
		
		dtp = (DatePicker) findViewById(R.id.dtp_data);
		Button b = (Button) findViewById(R.id.bt_test_data);
		
		dtp.updateDate(1975, 11, 30);
		
		b.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View v) {
				AlertDialog.Builder dialogo = new AlertDialog.Builder(TestDatePicker.this);
				String dia = String.valueOf(dtp.getDayOfMonth());
				String mes = String.valueOf(dtp.getMonth());
				String ano = String.valueOf(dtp.getYear());
				dialogo.setMessage("Data selecionada: " + dia + "/" + mes + "/" + ano);
				dialogo.setNegativeButton("OK", null);
				dialogo.setTitle("Data");
				dialogo.show();
			}
		});
		
	}

}
