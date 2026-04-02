package br.com.mcb.sms.service;

import java.util.ArrayList;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import br.com.mcb.sms.model.Sms;
import br.com.mcb.sms.util.SQL;

public class DaoSMS {

	private Context context;

	public DaoSMS(Context context) {
		this.context = context;
	}

	public ArrayList<Sms> getAll() {

		ArrayList<Sms> listSms = new ArrayList<Sms>();

		Database database = DB.getIntance(context);
		SQLiteDatabase db = database.getReadableDatabase();

		Cursor cursor = db.rawQuery(SQL.GET_OC_ALL, null);

		cursor.moveToFirst();
		
		while (!cursor.isAfterLast()) {
			Sms sms = new Sms();
			sms.setCodigo(cursor.getInt(0));
			sms.setMensagem(cursor.getString(1));
			sms.getCliente().setCodigo(cursor.getInt(2));
			sms.getCliente().setNome(cursor.getString(3));
			sms.getCliente().setCelular(cursor.getString(4));
			listSms.add(sms);
			cursor.moveToNext();
		}
		cursor.close();

		return listSms;

	}
	
	public void saveSms(Sms sms) {
		Database database = DB.getIntance(context);
		ContentValues values = new ContentValues();
		values.put(SQL.OC_COL_MENSAGEM, sms.getMensagem());
		values.put(SQL.OC_COL_ID_CLIENTE, sms.getCliente().getCodigo());
		database.insert(SQL.TABLE_OC, values);
	}

}
