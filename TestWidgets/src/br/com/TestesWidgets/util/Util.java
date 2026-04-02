package br.com.TestesWidgets.util;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;

public class Util {
	public static void ShowMessage(String mensagem, String titulo, Context c) {
		AlertDialog.Builder msg = new AlertDialog.Builder(c);
		msg.setTitle(titulo);
		msg.setMessage(mensagem);
		msg.setNeutralButton("OK", null);
		msg.show();
	}
	
	public static void SaveSetting(Context c, String secao, String key, String value) {
		SharedPreferences settings = c.getSharedPreferences(secao, 0);
		SharedPreferences.Editor editor = settings.edit();
		editor.putString(key, value);
		editor.commit();
	}
	
	public static String GetSetting(Context c, String secao, String key, String defValue) {
		SharedPreferences settings = c.getSharedPreferences(secao, 0);
		return settings.getString(key, defValue);
	}
}

