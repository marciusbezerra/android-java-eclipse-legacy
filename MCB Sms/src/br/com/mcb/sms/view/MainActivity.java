package br.com.mcb.sms.view;

import java.util.ArrayList;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;
import android.widget.Toast;
import br.com.mcb.sms.R;
import br.com.mcb.sms.adapter.MainAdapter;
import br.com.mcb.sms.model.Sms;
import br.com.mcb.sms.service.DaoSMS;

public class MainActivity extends Activity implements OnItemClickListener {
	
	private ListView listMain;
	private MainAdapter listAdapter;
	private ArrayList<Sms> listSms;
	
	@Override
	public void onBackPressed() {
		//Apenas um teste (minimiza mas não fecha a aplicação)
		moveTaskToBack(true);
		super.onBackPressed();
	}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        try {
            listSms = (new DaoSMS(this)).getAll();
            listAdapter = new MainAdapter(this, 0, listSms);
            
            fillList();
			
		} catch (Exception e) {
			Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
		}
    }

    private void fillList() {
    	listMain = (ListView)findViewById(R.id.list_main);
    	listMain.setOnItemClickListener(this);
    	listMain.setAdapter(listAdapter);
    	listMain.setCacheColorHint(Color.TRANSPARENT);
	}

	@Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.activity_main, menu);
        return true;
    }

	@Override
	public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
		Sms sms = (Sms)listAdapter.getItem(position);
		displaySms(sms);
	}

	private void displaySms(Sms sms) {
		Intent i = new Intent(MainActivity.this, SmsActivity.class);
		i.putExtra("sms", sms);
		startActivity(i);
	}
}
