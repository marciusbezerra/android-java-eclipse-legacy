package com.vitison.trumobile;

import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.vitison.trumobile.connection.Connection;
import com.vitison.trumobile.connection.Treatment;
import com.vitison.util.DateFormatUtil;
import com.vitison.util.Paginator;
import com.vitson.constants.ScaleConstants;

/**
 * <p>
 *  Class to implement the Scale Modified screen
 * </p>
 */
public class ScalesModifiedActivity extends ScaleTableActivity {
	
	public static boolean needToRefresh;
	
	protected Handler handler = new Handler(){

		@Override
		public void handleMessage(Message msg) {
			super.handleMessage(msg);
			if(msg.what == 100) {
				Treatment.toastMessage(getApplicationContext(), getString(R.string.msg_no_result_for_date));
			} else if(msg.what == 200){
				loadPage(paginator.getFirstPage());
			}
			
			/* refreshes pages info */
			if(HomeActivity.getInstance() != null){
				HomeActivity.getInstance().refreshPaginateForScaleModifed();
			}
		}
	};
	
	private Vector<View> tableViewVec = new Vector<View>();
	
	protected static ScalesModifiedActivity instance;
	
	public static ScalesModifiedActivity getInstance() {
		return instance;
	}
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		instance = this;
	}
	
	@Override
	protected void onResume() {
		super.onResume();
		if(needToRefresh){
			this.mainProcessingRestart();
			needToRefresh = false;
		}
	}
	
	// comunication webservice
	protected void recoverWs(String filter, String filterType) {
		
		garage = this.prefs.getString(ScaleConstants.GARAGE_PREF_ID, "0001");
		
		HashMap<String, Object> parameters = new HashMap<String, Object>();
		//params
		parameters.put("saiu", getString(R.string.saiumodified));
		parameters.put("garagem", garage);
		parameters.put("data", com.vitison.trumobile.HomeActivity.date);
		//connecting webservice
		Vector<HashMap<String, Object>> result = Connection.loadDataWs(METHOD_NAME, SOAP_ACTION, parameters, this);
		
		/* filter the result if specified */
		result = this.filterResult(result, filter, filterType);
		
		/* paginates the result */
		this.paginator = new Paginator(result, Integer.parseInt(this.prefs.getString(ScaleConstants.PAGE_SIZE_PREF_ID, "30")));
		
		//treatment error for not data in scales
		
		/* check if there is data */
		if (result.size() == 0) {
			//message alert
			handler.sendEmptyMessage(100);
		} else {
			handler.sendEmptyMessage(200);
		}
		
		// force garbage collection
		System.gc();
	}
	
	/**
	 * <p>
	 * Loads a page in the table
	 * </p>
	 * 
	 * @param data - Table page's data
	 */
	protected void loadPage(Vector<HashMap<String, Object>> data){
		TableLayout tableLayout = (TableLayout) findViewById(R.id.dynamic_table);
		tableLayout.removeViews(1, tableLayout.getChildCount()-1);
		boolean colorSwitch = false;
		if(data != null){
			//populate data in the table
			for (Iterator<HashMap<String, Object>> iterator = data.iterator(); iterator.hasNext();) {
			   HashMap<String, Object> map = iterator.next();
	
			   TableRow row = new TableRow(this);
			   
			   row.setGravity(Gravity.CENTER_VERTICAL);
			   row.setMinimumHeight(40);
			   row.setPadding(5, 0, 0, 0);
			   
			   if(!colorSwitch){
				   row.setBackgroundColor(Color.rgb(49, 48, 49));
				   row.setDrawingCacheBackgroundColor(Color.rgb(49, 48, 49));
			   } else {
				   row.setBackgroundColor(Color.rgb(39, 39, 39));
				   row.setDrawingCacheBackgroundColor(Color.rgb(39, 39, 39));
			   }
			   
			   colorSwitch = !colorSwitch;
	
			   Date dateHorarioInicioEscalado = DateFormatUtil.formatString2Date(map.get(ScaleConstants.HORARIOINICIO_ESCALADO).toString(),DateFormatUtil.FORMAT_CMIS_SQL);
			   String HorarioInicioEscalado = DateFormatUtil.formatDate2String(dateHorarioInicioEscalado,DateFormatUtil.FORMAT_TIME_DEFAULT);
	
			   Date dateHorarioFinalEscalado = DateFormatUtil.formatString2Date(map.get(ScaleConstants.HORARIOFINAL_ESCALADO).toString(),DateFormatUtil.FORMAT_CMIS_SQL);
			   String HorarioFinaloEscalado = DateFormatUtil.formatDate2String(dateHorarioFinalEscalado,DateFormatUtil.FORMAT_TIME_DEFAULT);
	
			   //mounting view
			   addViewRow(row, HorarioInicioEscalado);
			   addViewRow(row, map.get(ScaleConstants.VEI_CODIGO_ESCALADO));
		   	   addViewRow(row, map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO));
			   addViewRow(row, map.get(ScaleConstants.EPG_NOMEMOT_ESCALADO));
			   addViewRow(row, map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO));
			   addViewRow(row, map.get(ScaleConstants.EPG_NOMECOB_ESCALADO));
			   addViewRow(row, map.get(ScaleConstants.TBL_CODIGO_ESCALADO));
			   addViewRow(row, map.get(ScaleConstants.LIN_ESCALADO));
			   addViewRow(row, map.get(ScaleConstants.SEQUENCIAL_ESCALADO));
			   addViewRow(row, map.get(ScaleConstants.TURNO_ESCALADO));
			   addViewRow(row, HorarioFinaloEscalado);
			   addViewRow(row, map.get(ScaleConstants.EMT_CODIGO));
			  
			   tableLayout.addView(row, new TableLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));
		 	}
		}
	}
	
    private OnClickListener onClickListener = new OnClickListener() {
		
		@Override
		public void onClick(View v) {
			resetTableSelection();
	        v.setBackgroundColor(Color.rgb(15, 15, 15));
	        tableViewVec.add(v);
		}
	};
	
	/**
	 * <p>
	 * Adds table row's view for displaying it's content
	 * </p>
	 * 
	 * @param row - Table row
	 * @param obj - Table row content 
	 */
	public void addViewRow(TableRow row, Object obj) {
		if (obj != null) {
			TextView view = new TextView(this);
			view.setText(obj.toString());
			view.setTextSize(12);
			row.addView(view);
			row.setOnClickListener(onClickListener);
		} else {
			TextView view = new TextView(this);
			view.setText("");
			row.addView(view);
			row.setOnClickListener(onClickListener);
		}
	}
	
	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);
		
		if(resultCode == RESULT_OK){
			mainProcessingRestart();
		} 
	}
	
	/**
	 * </p>
	 *  Resets table selection
	 * </p>
	 */
	private void resetTableSelection(){
		Enumeration<View> tableViewEnum = tableViewVec.elements();
		while(tableViewEnum.hasMoreElements()){
			View v = tableViewEnum.nextElement();
			v.setBackgroundColor(v.getDrawingCacheBackgroundColor());
			tableViewVec.remove(v);
		}
	}
}