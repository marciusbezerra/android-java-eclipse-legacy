package com.mcb.pushnotifications;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.zip.Inflater;

import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.StatusLine;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.gcm.GoogleCloudMessaging;

import android.support.v7.app.ActionBarActivity;
import android.support.v4.app.Fragment;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends ActionBarActivity {
	
	private final static int PLAY_SERVICES_RESOLUTION_REQUEST = 9000;
	public final static String EXTRA_MESSAGE = "message";
	public final static String PROPERTY_REG_ID = "registration_id";
	public final static String PROPERTY_APP_VERISON = "appVersion";
	public final static String TAG = "PushNotifications";
	
	private static TextView txtStatus;
	private static Button btCopy;
	private static TextView txtMsg;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);

		if (savedInstanceState == null) {
			getSupportFragmentManager().beginTransaction()
					.add(R.id.container, new PlaceholderFragment()).commit();
		}
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.main, menu);
		return true;
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		// Handle action bar item clicks here. The action bar will
		// automatically handle clicks on the Home/Up button, so long
		// as you specify a parent activity in AndroidManifest.xml.
		int id = item.getItemId();
		if (id == R.id.action_settings) {
			return true;
		}
		return super.onOptionsItemSelected(item);
	}

	/**
	 * A placeholder fragment containing a simple view.
	 */
	public static class PlaceholderFragment extends Fragment {
		
		private Context context;
		private GoogleCloudMessaging gcm;
		private String regid;
		String SenderId = "240996720417";

		public PlaceholderFragment() {
		}

		@Override
		public View onCreateView(LayoutInflater inflater, ViewGroup container,
				Bundle savedInstanceState) {
			View rootView = inflater.inflate(R.layout.fragment_main, container,
					false);
			txtStatus = (TextView)rootView.findViewById(R.id.txt_status);
			txtMsg = (TextView)rootView.findViewById(R.id.txt_msg);
			btCopy = (Button)rootView.findViewById(R.id.bt_copy);
			
			context = getActivity().getApplicationContext();
			
			btCopy.setVisibility(View.GONE);
			
			Intent intent = getActivity().getIntent();
			if (intent.hasExtra("MSG")) {
				txtMsg.setText(intent.getStringExtra("MSG"));
				btCopy.setVisibility(View.VISIBLE);
				
				btCopy.setOnClickListener(new View.OnClickListener() {
					
					@Override
					public void onClick(View v) {
						ClipboardManager clipboardManager = (ClipboardManager) getActivity().getSystemService(CLIPBOARD_SERVICE);
						ClipData clipData = ClipData.newPlainText("label", txtMsg.getText().toString());
						clipboardManager.setPrimaryClip(clipData);
					}
				});
			}
			
			if (checkPlayService()) {
				gcm = GoogleCloudMessaging.getInstance(context);
				regid = getRegistrationId(context);
				
				if (regid.isEmpty()) {
					registerInBackground();
				} else {
					Log.i(TAG, "Nenhuma Google Play Service API encontrada!");
				}
			}
			
			
			return rootView;
		}
		
		private boolean checkPlayService() {
			int resultCode = GooglePlayServicesUtil.isGooglePlayServicesAvailable(getActivity());
			if (resultCode != ConnectionResult.SUCCESS) {
				if (GooglePlayServicesUtil.isUserRecoverableError(resultCode)) {
					GooglePlayServicesUtil.getErrorDialog(resultCode, getActivity(), 
							PLAY_SERVICES_RESOLUTION_REQUEST).show();
				} else {
					Log.i(TAG, "Dispositivo não suportado!");
					getActivity().finish();
				}
				return false;
			}
			return true;
		}
		
		private String getRegistrationId(Context context2) {
			final SharedPreferences prefs = getGCMPreferences(context);
			String registrationId = prefs.getString(PROPERTY_REG_ID, "");
			
			if (registrationId.isEmpty()) {
				Log.i(TAG, "Registro não encontrado!");
				return "";
			}
			
			int registeredVersion = prefs.getInt(PROPERTY_APP_VERISON, Integer.MIN_VALUE);
			int currentVersion = getAppVerion(context);
			
			if (registeredVersion != currentVersion) {
				Log.i(TAG, "Versão do APP mudou!");
				return "";
			}
			
			return registrationId;
		}

		private int getAppVerion(Context ctx) {
			try {
				PackageInfo packageInfo = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0);
				return packageInfo.versionCode;
			} catch (NameNotFoundException e) {
				throw new RuntimeException("Não foi possível saber o nome do package: "+e.getMessage());
			}
		}

		private SharedPreferences getGCMPreferences(Context ctx) {
			return getActivity().getSharedPreferences(MainActivity.class.getSimpleName(), Context.MODE_PRIVATE);
		}
		
		private void registerInBackground() {
			new AsyncTask<Void, Integer, String>() {

				@Override
				protected String doInBackground(Void... params) {
					String msg = "";
					try {
						if (gcm == null) 
							gcm = GoogleCloudMessaging.getInstance(context);
						regid = gcm.register(SenderId);
						msg = "Device registered, registration id = " + regid;
						sendRegistrationIdToBackend();
						storeRegistrationId(context, regid);
					} catch (IOException e) {
						msg = "Error: " + e.getMessage();
					}
					return msg;
				}

				private void storeRegistrationId(Context ctx, String regid) {
					final SharedPreferences prefs = getGCMPreferences(ctx);
					int appVersion = getAppVerion(ctx);
					Log.i(TAG, "Salvando RegId "+regid+" para a versão "+ appVersion);
					SharedPreferences.Editor editor = prefs.edit();
					editor.putString(PROPERTY_APP_VERISON, regid);
					editor.putInt(PROPERTY_APP_VERISON, appVersion);
					editor.commit();
				}

				private void sendRegistrationIdToBackend() throws ClientProtocolException, IOException {
					
					HttpClient httpClient = new DefaultHttpClient();
					String url = "http://marleidebolsas.web366.kinghost.net/push/PushRegistration/SendId?regId="+regid;
					HttpResponse response = httpClient.execute(new HttpGet(url));
					StatusLine statusLine = response.getStatusLine();
					
					if (statusLine.getStatusCode() == HttpStatus.SC_OK) {
						ByteArrayOutputStream out = new ByteArrayOutputStream();
						response.getEntity().writeTo(out);
						out.close();
						String responseStr = out.toString();
						if (!responseStr.equals("OK")) {
							throw new IOException(url+" não foi possível postar o RegId");
						}
					}else {
						response.getEntity().getContent().close();
						throw new IOException(statusLine.getReasonPhrase());
					}
					
					Intent intent = new Intent(Intent.ACTION_SENDTO);
					intent.setType("text/plain");
					intent.putExtra(Intent.EXTRA_STREAM, "PushNotifications novo Registration Id");
					intent.putExtra(Intent.EXTRA_TEXT, "Registration Id");
				}

				@Override
				protected void onPostExecute(String msg) {
					txtStatus.append(msg);
					super.onPostExecute(msg);
				}
			}.execute(null, null, null);
		}

		@Override
		public void onResume() {
			checkPlayService();
			super.onResume();
		}


	}
}
