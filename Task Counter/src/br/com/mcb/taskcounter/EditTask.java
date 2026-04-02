package br.com.mcb.taskcounter;

import java.util.ArrayList;
import java.util.List;

import br.com.mcb.taskcounter.adapters.StatusAdapter;
import br.com.mcb.taskcounter.models.Status;
import android.app.Activity;
import android.os.Bundle;
import android.widget.NumberPicker;
import android.widget.Spinner;

public class EditTask extends Activity {
	
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_task);
        
        setupNumPickets();
    }
	
	private void setupNumPickets() {
		String[] horas = new String[24];
		String[] minutos = new String[12];
		
		for (int i = 0; i < horas.length; i++)
			horas[i] = Integer.toString(i);
		
        for (int i = 0; i < minutos.length; i++) 
        	minutos[i] = Integer.toString(i * 5);
        
        NumberPicker npHor = (NumberPicker) findViewById(R.id.et_horas);
        NumberPicker npMin = (NumberPicker) findViewById(R.id.et_minutos);
        
        npHor.setMaxValue(horas.length - 1);
        npHor.setMinValue(0);
        npHor.setWrapSelectorWheel(false);
        npHor.setDisplayedValues(horas);
        
        npMin.setMaxValue(minutos.length - 1);
        npMin.setMinValue(0);
        npMin.setWrapSelectorWheel(false);
        npMin.setDisplayedValues(minutos);
	}
}

