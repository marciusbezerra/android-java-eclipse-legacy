package br.com.mcb.mcbserviceapplication.db;

import java.text.ParseException;
import java.util.LinkedList;
import java.util.List;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import br.com.mcb.mcbserviceapplication.MCBServiceApp;
import br.com.mcb.mcbserviceapplication.model.InfoReceived;

public class InfoReceivedRepo {

	private static final String TABLE_INFORECEIVED = "InfoReceived";
	private static final String KEY_ID = "id";
	private static final String KEY_RECEIVED = "received";
	private static final String KEY_CONTENT = "content";
	private static final String KEY_SENT = "sent";

	private static final String[] COLUMNS = { KEY_ID, KEY_RECEIVED,
			KEY_CONTENT, KEY_SENT };

	public void addInfoReceived(InfoReceived infoReceived) {
		Log.i(MCBServiceApp.TAG, infoReceived.toString());

		MCBSQLiteHelper helper = new MCBSQLiteHelper(MCBServiceApp.getContext());
		SQLiteDatabase db = helper.getWritableDatabase();

		ContentValues values = new ContentValues();
		values.put(KEY_RECEIVED,
				MCBSQLiteHelper.getDateTime(infoReceived.getReceived()));
		values.put(KEY_CONTENT, infoReceived.getContent()); 
		values.put(KEY_SENT, infoReceived.getSent()); 

		db.insert(TABLE_INFORECEIVED, null, values);
		db.close();
	}
	
	public void deleteInfoReceived(int id) {
		Log.i(MCBServiceApp.TAG, String.valueOf(id));

		MCBSQLiteHelper helper = new MCBSQLiteHelper(MCBServiceApp.getContext());
		SQLiteDatabase db = helper.getWritableDatabase();

		db.delete(TABLE_INFORECEIVED, KEY_ID + " = ?", new String[] { String.valueOf(id) });

		db.close();
	}
	
	public void deleteAllInfoReceived() {
		Log.i(MCBServiceApp.TAG, "deleteAllInfoReceived");

		MCBSQLiteHelper helper = new MCBSQLiteHelper(MCBServiceApp.getContext());
		SQLiteDatabase db = helper.getWritableDatabase();

		db.delete(TABLE_INFORECEIVED, null, null);

		db.close();
	}

	public InfoReceived getInfoReceived(int id) throws Exception {

		MCBSQLiteHelper helper = new MCBSQLiteHelper(MCBServiceApp.getContext());
		SQLiteDatabase db = helper.getWritableDatabase();

		Cursor cursor = db.query(TABLE_INFORECEIVED, COLUMNS, " id = ?",
				new String[] { String.valueOf(id) }, null, // group by
				null, // having
				null, // order by
				null); // limit

		if (cursor != null)
			cursor.moveToFirst();

		InfoReceived infoReceived = new InfoReceived();
		infoReceived.setId(Integer.parseInt(cursor.getString(0)));
		infoReceived.setReceived(MCBSQLiteHelper.setDateTime(cursor
				.getString(1)));
		infoReceived.setContent(cursor.getString(2));
		infoReceived.setSent(cursor.getString(3) == "1" ? true : false);

		Log.i(MCBServiceApp.TAG, infoReceived.toString());

		return infoReceived;
	}

	public List<InfoReceived> getAllInfoReceiveds(int limite)
			throws ParseException {
		List<InfoReceived> infoReceiveds = new LinkedList<InfoReceived>();

		String query = "SELECT * FROM " + TABLE_INFORECEIVED 
				+ " ORDER BY "	+ KEY_RECEIVED +
				(limite > 0 ? " LIMIT " + String.valueOf(limite) : "");

		MCBSQLiteHelper helper = new MCBSQLiteHelper(MCBServiceApp.getContext());
		SQLiteDatabase db = helper.getWritableDatabase();

		Cursor cursor = db.rawQuery(query, null);

		InfoReceived infoReceived = null;
		if (cursor.moveToFirst()) {
			do {
				infoReceived = new InfoReceived();
				infoReceived.setId(Integer.parseInt(cursor.getString(0)));
				infoReceived.setReceived(MCBSQLiteHelper.setDateTime(cursor
						.getString(1)));
				infoReceived.setContent(cursor.getString(2));
				infoReceived.setSent(cursor.getString(3) == "1" ? true : false);

				infoReceiveds.add(infoReceived);
			} while (cursor.moveToNext());
		}

		Log.i(MCBServiceApp.TAG, infoReceiveds.toString());

		return infoReceiveds;
	}

}
