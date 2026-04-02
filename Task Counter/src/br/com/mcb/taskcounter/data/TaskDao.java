package br.com.mcb.taskcounter.data;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.format.DateFormat;
import br.com.mcb.taskcounter.models.Status;
import br.com.mcb.taskcounter.models.Task;

public class TaskDao {
	
	private DatabaseHelper helper;
	
	public TaskDao(Context context) {
		helper = new DatabaseHelper(context);		
	}
	
	public List<Task> GetTasksByStatus(Status status) {
		SQLiteDatabase db = helper.getReadableDatabase();
		Cursor c = db.rawQuery("SELECT * FROM "+DatabaseHelper.tasksTableName+
				" WHERE "+DatabaseHelper.tasksColStatus+"=? ORDER BY "+
				DatabaseHelper.tasksColOrder+","+DatabaseHelper.tasksColId, 
				new String[] {status.getId()});
		List<Task> list = new ArrayList<Task>();
		if (c.moveToFirst()) {
			do {
				String timeStr = c.getString(c
						.getColumnIndex(DatabaseHelper.tasksColEstimatedTime)); 
				SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");
//				Date estimatedTime = (Date)format.parse(timeStr);
				
//				Task task = new Task(
//						c.getInt(c.getColumnIndex(DatabaseHelper.tasksColId)),
//						c.getInt(c.getColumnIndex(DatabaseHelper.tasksColOrder)),
//						c.getString(c
//								.getColumnIndex(DatabaseHelper.tasksColDescription)),
//								estimatedTime,
//						c.getInt(c
//								.getColumnIndex(DatabaseHelper.tasksColStatus)),
//						c.getInt(c.getColumnIndex(DatabaseHelper.tasksColDiary)),
//						c.getInt(c
//								.getColumnIndex(DatabaseHelper.tasksColVisible)));
//				list.add(task);
			} while (c.moveToNext());
		}
		return list;
	}
	
	public void InsertTask(Task task) {
		
	}
	
	public void DeleteTask(Task task) {
		
	}
	
	public void EditTask(Task task) {
		
	}
}
