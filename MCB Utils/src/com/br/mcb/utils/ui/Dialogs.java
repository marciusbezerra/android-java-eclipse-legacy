package com.br.mcb.utils.ui;

import android.app.AlertDialog;
import android.content.Context;

public class Dialogs {
	public static void showMessage(String msg, String titulo, Context context) {
		AlertDialog.Builder dialog = new AlertDialog.Builder(context);
		dialog.setTitle(titulo);
		dialog.setMessage(msg);
		dialog.setPositiveButton("OK", null);
		dialog.setCancelable(false);
		dialog.create().show();
	}
}
