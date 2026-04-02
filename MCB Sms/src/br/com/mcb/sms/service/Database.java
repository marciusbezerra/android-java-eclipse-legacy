package br.com.mcb.sms.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;
import br.com.mcb.sms.util.SQL;

public class Database extends SQLiteOpenHelper {

	private Context context;

	public Database(Context context) {
		super(context, SQL.DBNAME, null, SQL.DBVERSION);
		this.context = context;
	}

	@Override
	public void onCreate(SQLiteDatabase db) {

		db.execSQL(SQL.CREATE_CLIENTE);
		db.execSQL(SQL.CREATE_OC);

		Toast.makeText(context, "Tabelas criadas!", Toast.LENGTH_LONG).show();

		ContentValues obj = new ContentValues();

		obj.put("NOME", "MARCIUS CARNEIRO BEZERRA (EXEMPLO)");
		obj.put("CELULAR", "8588559172");
		db.insert(SQL.TABLE_CLIENTE, null, obj);

		obj = new ContentValues();
		obj.put("NOME", "LIA CARNEIRO BEZERRA (EXEMPLO)");
		obj.put("CELULAR", "8588888888");
		db.insert(SQL.TABLE_CLIENTE, null, obj);

		obj = new ContentValues();
		obj.put("NOME", "CHICA DA SILVA (EXEMPLO)");
		obj.put("CELULAR", "8599995555");
		db.insert(SQL.TABLE_CLIENTE, null, obj);

		Toast.makeText(context, "Criados clientes de exemplo!",
				Toast.LENGTH_LONG).show();

		obj = new ContentValues();
		obj.put("MENSAGEM", "Erro ao Salvar o Cliente! (EXEMPLO)");
		obj.put("ID_CLIENTE", "1");
		db.insert(SQL.TABLE_OC, null, obj);

		obj = new ContentValues();
		obj.put("MENSAGEM", "Erro ao Salvar a Fatura! (EXEMPLO)");
		obj.put("ID_CLIENTE", "2");
		db.insert(SQL.TABLE_OC, null, obj);

		Toast.makeText(context, "Criados OCs de exemplo!", Toast.LENGTH_LONG)
				.show();
	}

	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
	}

	public long insert(String table, ContentValues values) {
		SQLiteDatabase db = this.getWritableDatabase();
		long row = db.insertOrThrow(table, null, values);
		db.close();
		return row;
	}

}
