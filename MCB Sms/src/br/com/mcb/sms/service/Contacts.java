package br.com.mcb.sms.service;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract.PhoneLookup;

public class Contacts {
	
	public static String getNomeContato(Context context, String telefone) {
		Uri uri = Uri.withAppendedPath(PhoneLookup.CONTENT_FILTER_URI, Uri.encode(telefone));
		Cursor cursor = context.getContentResolver().query(uri, new String[] { PhoneLookup.DISPLAY_NAME }, 
				null, null, null);
		if (cursor.getCount() == 0)
			return telefone;
		else {
			return cursor.getString(0);
		}
	}
}
