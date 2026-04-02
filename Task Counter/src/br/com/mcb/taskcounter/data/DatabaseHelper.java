package br.com.mcb.taskcounter.data;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
	
	public static final String databaseName = "TaskCounter";
	public static final String tasksTableName = "Tasks";
	public static final String tasksColId = "Id";
	public static final String tasksColOrder = "Order";
	public static final String tasksColDescription = "Description";
	public static final String tasksColEstimatedTime = "EstimatedTime";
	public static final String tasksColStatus = "Status";
	public static final String tasksColDiary = "Diary";
	public static final String tasksColVisible = "Visible";

	public DatabaseHelper(Context context) {
		super(context, databaseName, null, 1);
	}
	
	private void insertDemoTasks(SQLiteDatabase db) {
		db.execSQL("INSERT INTO "+tasksTableName+
				" VALUE (0,"+
				"\"Tarefa Exemplo..\","+ //todo: tranduzir depois
				"\"00:30:00\","+
				"0,"+
				"0);");
	}

	@Override
	public void onCreate(SQLiteDatabase db) {
		db.execSQL("CREATE TABLE "+tasksTableName+
				" ("+tasksColId+" INTEGER PRIMARY KEY AUTO INCREMENT,"+
				tasksColOrder+" INTEGER,"+
				tasksColDescription+" TEXT,"+
				tasksColEstimatedTime+" TEXT,"+
				tasksColStatus+" INTEGER,"+
				tasksColDiary+" INTEGER" +
				tasksColVisible+" INTEGER DEFAULT 1);");
		insertDemoTasks(db);
	}

	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
		db.execSQL("DROP TABLE IF EXISTS "+tasksTableName);
		onCreate(db);
	}

}
