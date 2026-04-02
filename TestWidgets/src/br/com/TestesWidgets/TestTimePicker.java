package br.com.TestesWidgets;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TimePicker;

public class TestTimePicker extends Activity {

	TimePicker tp;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.test_time_picker);
		
		Button btMostrar = (Button) findViewById(R.id.bt_tmp_timepicker);
		tp = (TimePicker) findViewById(R.id.tmp_timepicker);
		
		btMostrar.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View v) {
				AlertDialog.Builder dlg = new AlertDialog.Builder(TestTimePicker.this);
				String horas = String.valueOf(tp.getCurrentHour());
				String minutos = String.valueOf(tp.getCurrentMinute());
				dlg.setTitle("Hora");
				dlg.setMessage(horas + ":" + minutos);
				dlg.setNeutralButton("OK", null);
				dlg.show();
			}
		});
		
	}

	

}
