package com.vitison.trumobile.connection;

import android.content.Context;
import android.view.Gravity;
import android.widget.Toast;

/**
 * <p>
 *  Class to implement treatment application
 * </p>
 */
public class Treatment {

	/**
	 * <p>
	 *  Show toast message
	 * </p>
	 * 
	 * @param con
	 * @param msg
	 */
	public static void toastMessage(Context con, String msg){
		Context context = con;
		CharSequence text = msg;
		int duration = Toast.LENGTH_LONG;
		Toast toast = Toast.makeText(context, text, duration);
		toast.setGravity(Gravity.CENTER | Gravity.CENTER, 0, 0);
		toast.show();
	}
}
