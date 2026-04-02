package com.vitison.trumobile;

import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Bundle;
import android.preference.CheckBoxPreference;
import android.preference.EditTextPreference;
import android.preference.Preference;
import android.preference.PreferenceActivity;

import com.vitison.trumobile.connection.Treatment;
import com.vitson.constants.ScaleConstants;

/**
 * <p>
 *  Class to represents the configuration login of the application
 * </p>
 */
public class ConfigLoginActivity extends PreferenceActivity {

	// Configuration Login
	public static EditTextPreference prefs_custom_ip;
	public static CheckBoxPreference prefs_use_custom_proxy;
	public static EditTextPreference prefs_custom_proxy;
	public static EditTextPreference prefs_custom_proxy_port;
	private SharedPreferences prefs;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setProgressBarIndeterminateVisibility(true);
		addPreferencesFromResource(R.layout.config_login);
		
		prefs = getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, MODE_PRIVATE);
		prefs_custom_ip = (EditTextPreference) findPreference("prefs_custom_ip");
		prefs_use_custom_proxy = (CheckBoxPreference) findPreference("prefs_use_custom_proxy");
		prefs_custom_proxy = (EditTextPreference) findPreference("prefs_custom_proxy");
		prefs_custom_proxy_port = (EditTextPreference) findPreference("prefs_custom_proxy_port");

		prefs_custom_ip.setOnPreferenceChangeListener(customIpEditTextListener);
		prefs_use_custom_proxy.setOnPreferenceChangeListener(customProxyCheckboxListener);
		prefs_custom_proxy.setOnPreferenceChangeListener(customProxyEditTextListener);
		prefs_custom_proxy_port.setOnPreferenceChangeListener(customProxyPortEditTextListener);
	}

	@Override
	protected void onStop() {
		super.onStop();

		if (prefs_use_custom_proxy.isChecked()) {

			if (testCustomProxy(null, null) == 1 || testCustomProxy(null, null) == 2) {
				prefs_use_custom_proxy.setChecked(false);
				Treatment.toastMessage(getApplicationContext(), getString(R.string.prefs_use_custom_proxy_error));
			}
		}
	}

	private int testCustomProxy(String proxy, String port) {
		int validProxy = 0;

		String customProxy;
		String customPort;

		if (proxy != null)
			customProxy = proxy;
		else
			customProxy = prefs_custom_proxy.getText();

		if (port != null)
			customPort = port;
		else
			customPort = prefs_custom_proxy_port.getText();

		// Invalid ip address
		if (!validateIP(customProxy)) {
			validProxy = 1;
		}

		// Invalid port number
		try {
			int portInt = Integer.parseInt(customPort);
			if (portInt < 0 || portInt > 65535) {
				validProxy = 2;
			}
		} catch (NumberFormatException npe) {
			npe.printStackTrace();
			validProxy = 2;
		}
		return validProxy;
	}
	
	// Method that helps validate IP addresses.
	private final static boolean validateIP(String ipAddress) {
		String[] parts = ipAddress.split("\\.");

		if (parts.length != 4) {
			return false;
		}

		for (String s : parts) {
			int i = Integer.parseInt(s);

			if ((i < 0) || (i > 255)) {
				return false;
			}
		}
		
		return true;
	}

	private Preference.OnPreferenceChangeListener customIpEditTextListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString("prefs_custom_ip", newValue.toString());
			editor.commit();
			return true;
		}
	};

	private Preference.OnPreferenceChangeListener customProxyCheckboxListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putBoolean("prefs_use_custom_proxy", Boolean.parseBoolean(newValue.toString()));
			editor.commit();
			return true;
		}
	};

	private Preference.OnPreferenceChangeListener customProxyEditTextListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString("prefs_custom_proxy", newValue.toString());
			editor.commit();
			return true;
		}
	};

	private Preference.OnPreferenceChangeListener customProxyPortEditTextListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString("prefs_custom_proxy_port", newValue.toString());
			editor.commit();
			return true;
		}
	};
}