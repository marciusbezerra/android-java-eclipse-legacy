package com.example.listtest;

import android.os.Bundle;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        String[] countries = new String[] {"Brasil", "Bélgica", "Itália", "Holanda", "Japão", "Alemanha", "França"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, 
        		android.R.layout.simple_dropdown_item_1line, countries);
        AutoCompleteTextView t = (AutoCompleteTextView)findViewById(R.id.auto_complete);
        t.setThreshold(1);
        t.setAdapter(adapter);
        t.setText("Digite um país");       
        
        Button btShow = (Button)findViewById(R.id.bt_show);
        
        btShow.setOnClickListener(new View.OnClickListener() {
			
			public void onClick(View v) {
				LayoutInflater inflater = (LayoutInflater)getSystemService(Context.LAYOUT_INFLATER_SERVICE);
				View view = inflater.inflate(R.layout.activity_main, null);
				Toast toast = new Toast(MainActivity.this);
				toast.setView(view);
				toast.setDuration(Toast.LENGTH_LONG);
				toast.show();
			}
		});
    }

    @Override
	public View onCreateView(String name, Context context, AttributeSet attrs) {


		return super.onCreateView(name, context, attrs);
	}

	@Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.activity_main, menu);
        return true;
    }
}
