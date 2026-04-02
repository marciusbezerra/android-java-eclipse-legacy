package br.com.mcb.sms.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import br.com.mcb.sms.model.Cliente;
import br.com.mcb.sms.util.SQL;

public class DaoCliente {

	private Context context;

	public DaoCliente(Context context) {
		this.context = context;
	}

	public Cliente getCliente(String telefone) {

		Database database = DB.getIntance(context);
		SQLiteDatabase db = database.getReadableDatabase();

		Cursor cursor = db.rawQuery(SQL.GET_CLIENTE, new String[] { telefone });

		cursor.moveToFirst();
		
		Cliente cliente = null;

		while (!cursor.isAfterLast()) {
			cliente = new Cliente();
			cliente.setCodigo(cursor.getInt(0));
			cliente.setNome(cursor.getString(1));
			cliente.setCelular(cursor.getString(2));
			cursor.moveToNext();
		}

		cursor.close();

		return cliente;
	}

	public void saveCliente(Cliente cliente) {
		Database database = DB.getIntance(context);
		ContentValues obj = new ContentValues();
		obj.put(SQL.CLIENTE_COL_NOME, cliente.getNome());
		obj.put(SQL.CLIENTE_COL_CELULAR, cliente.getCelular());
		database.insert(SQL.TABLE_CLIENTE, obj);
	}
}
