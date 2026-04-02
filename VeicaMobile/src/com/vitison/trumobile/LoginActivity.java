package com.vitison.trumobile;

import java.util.HashMap;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.vitison.trumobile.connection.Connection;
import com.vitison.trumobile.connection.Treatment;
import com.vitson.constants.ScaleConstants;

/**
 * <p>
 *  Class to implement the Login Screen
 * </p>
 */
public class LoginActivity extends Activity {

	private static final String SOAP_ACTION = "http://tempuri.org/ValidarUsuario";
	private static final String METHOD_NAME = "ValidarUsuario";

	public EditText un, pw;
	public TextView error;
	public Button ok;

	private static LoginActivity instance;
	private boolean loggedIn;
	
	private Handler handler = new Handler(){

		@Override
		public void handleMessage(Message msg) {
			super.handleMessage(msg);
			if(!loggedIn){
				Treatment.toastMessage(getApplicationContext(), getString(R.string.msg_check_data));
			}
		}
	};

	public static LoginActivity getInstance() {
		return instance;
	}

	// Create Menu with about and configuration items
	public boolean onCreateOptionsMenu(Menu menu) {
		MenuInflater inflater = getMenuInflater();
		inflater.inflate(R.menu.login, menu);
		return true;
	}

	// Actions to item selected
	public boolean onOptionsItemSelected(MenuItem item) {
		switch (item.getItemId()) {
		
		// Configuration
		case R.id.config:
			// Redirect the Configuration
			Intent it = new Intent(getApplicationContext(), ConfigLoginActivity.class);
			startActivity(it);
			break;
			
		// About
		case R.id.about:
			// Resources
			Resources res = getResources();
			
			// Add dialog view with about application
			final Dialog dialog = new Dialog(this);
			dialog.setContentView(R.layout.about_dialog);
			dialog.setTitle("Sobre");
			
			try {
				//Get Version Name
			    String version = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
			    
			    // Format Version Name
				String textVersion = String.format(res.getString(R.string.version), version);
				
				// Show Version Name
				TextView versionName = (TextView) dialog.findViewById(R.id.version);
				versionName.setText(textVersion);
			}
			catch (NameNotFoundException e) {
			    Log.v("Version not found", e.getMessage());
			}

			// Add back button on the about dialog
			Button button = (Button) dialog.findViewById(R.id.button1);
			button.setOnClickListener(new OnClickListener() {
				public void onClick(View v) {
					dialog.cancel();
				}
			});

			// Show about dialog
			dialog.show();
			break;
		}
		return true;
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		instance = this;
		setContentView(R.layout.login);
		un = (EditText) findViewById(R.id.et_un);
		pw = (EditText) findViewById(R.id.et_pw);
		ok = (Button) findViewById(R.id.btn_login);

		ok.setOnClickListener(new View.OnClickListener() {
			public void onClick(View v) {
				performLogin();
			}
		});
	}
	
	private void performLogin(){
		loggedIn = false;
		final ProgressDialog myProgressDialog = ProgressDialog.show(LoginActivity.this,
				getString(R.string.msg_waiting), getString(R.string.msg_login), true, true);
		Thread thread = new Thread("Background2") {
			public void run() {
				HashMap<String, Object> parameters = new HashMap<String, Object>();
				parameters.put("userName", un.getText().toString());
				parameters.put("password", pw.getText().toString());
				try {
					//webservice address
					String url = getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, MODE_PRIVATE).getString("prefs_custom_ip",
							                                                          getApplication().getResources().getString(R.string.value_ws_address));
					Log.d("TrueMobile", "URL: " + url);
					//method passing for webservice, parameters and address
					String resultString = Connection.loginWs(METHOD_NAME,SOAP_ACTION, parameters, url, getApplicationContext());
					Log.d("TrueMobile", "resultString: " + resultString);
					//convert values to string
					String res = resultString.toString();
					//validation login
					if (res.equals("true")) {
						myProgressDialog.dismiss();
						loggedIn = true;
						// Loads the application
						Intent intent = new Intent();
						intent = new Intent(getApplicationContext(),HomeActivity.class);
						startActivity(intent);
					} else if (res.equals("false")) {
						myProgressDialog.dismiss();
						// Show error message
						Treatment.toastMessage(getApplicationContext(), getString(R.string.msg_wrong_data_login));
					} else {
						Log.d("TrueMobile","Login result: " + res);
						myProgressDialog.dismiss();
						Treatment.toastMessage(getApplicationContext(), getString(R.string.msg_check_data));
					}
				} catch (Throwable e) {
					Log.d("TrueMobile","Login excpetion: " + Log.getStackTraceString(e));
					myProgressDialog.dismiss();
					handler.sendEmptyMessage(0);
				}	
			}
		};
		thread.start();
	}
}