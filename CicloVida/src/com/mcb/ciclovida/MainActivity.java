package com.mcb.ciclovida;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.widget.Toast;

public class MainActivity extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		Toast.makeText(this, "onCreate", Toast.LENGTH_LONG).show();
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.main, menu);
		return true;
	}

	@Override
	protected void onPause() {
		Toast.makeText(this, "onPause", Toast.LENGTH_LONG).show();
		super.onPause();
	}

	@Override
	protected void onRestart() {
		Toast.makeText(this, "onRestart", Toast.LENGTH_LONG).show();
		super.onRestart();
	}

	@Override
	protected void onResume() {
		Toast.makeText(this, "onResume", Toast.LENGTH_LONG).show();
		super.onResume();
	}

	@Override
	protected void onStart() {
		Toast.makeText(this, "onStart", Toast.LENGTH_LONG).show();
		super.onStart();
	}

	@Override
	protected void onStop() {
		Toast.makeText(this, "onStop", Toast.LENGTH_LONG).show();
		super.onStop();
	}
	
	

}
