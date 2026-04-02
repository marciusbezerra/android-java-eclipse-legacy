package com.vitison.trumobile;

import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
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
 *  Class to implement the Scale Today screen
 * </p>
 */
public class ScalesTodayActivity extends ScaleTableActivity {
	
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
				HomeActivity.getInstance().refreshPaginateForScaleToday();
			}
		}
	};
	
	private Vector<View> tableViewVec = new Vector<View>();
	
	protected static ScalesTodayActivity instance;
	
	public static ScalesTodayActivity getInstance() {
		return instance;
	}
	
	//private TableLayout tableLayout;
	
	private TableRow selectedRow;
	private final int EXIT_SCALE_ACTION_DIALOG_ID = 0;
	
	private Button cancelBt;
	private Button confirmBt;
	private CheckBox checkExitScale;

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
		parameters.put("saiu", getString(R.string.saiutoday));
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
	
    private OnLongClickListener onLongClickListener = new OnLongClickListener() {
	
		@Override
		public boolean onLongClick(View v) {
			resetTableSelection();
			v.setBackgroundColor(Color.rgb(15, 15, 15));
			tableViewVec.add(v);
			selectedRow = (TableRow) v;
			showDialog(EXIT_SCALE_ACTION_DIALOG_ID);
			//callEditActivity((TableRow) v);
			return true;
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
			row.setOnLongClickListener(onLongClickListener);
		} else {
			TextView view = new TextView(this);
			view.setText("");
			row.addView(view);
			row.setOnClickListener(onClickListener);
			row.setOnLongClickListener(onLongClickListener);
		}
	}
	
	/**
	 * <p>
	 *  Opens the edit activity for setting the exits  
	 * </p> 
	 * 
	 * @param row
	 */
	private void callEditActivity(TableRow row){
	
		HashMap<String, String> map = new HashMap<String, String>();
		
		TextView v = (TextView)row.getChildAt(0);
		map.put(ScaleConstants.HORARIO_INICIO, v.getText().toString());
		v = (TextView)row.getChildAt(1);
		map.put(ScaleConstants.VEI_CODIGO_ESCALADO, v.getText().toString());
		v = (TextView)row.getChildAt(2);
		map.put(ScaleConstants.EPG_CODIGOMOT_ESCALADO, v.getText().toString());
		v = (TextView)row.getChildAt(3);
		map.put(ScaleConstants.EPG_NOMEMOT_ESCALADO, v.getText().toString());
		v = (TextView)row.getChildAt(4);
		map.put(ScaleConstants.EPG_CODIGOCOB_ESCALADO, v.getText().toString());
		v = (TextView)row.getChildAt(5);
		map.put(ScaleConstants.EPG_NOMECOB_ESCALADO, v.getText().toString());
		v = (TextView)row.getChildAt(6);
		map.put(ScaleConstants.TBL_CODIGO_ESCALADO, v.getText().toString());
		v = (TextView)row.getChildAt(7);
		map.put(ScaleConstants.LIN_ESCALADO, v.getText().toString());
		v = (TextView)row.getChildAt(8);
		map.put(ScaleConstants.SEQUENCIAL_ESCALADO, v.getText().toString());
		v = (TextView)row.getChildAt(9);
		map.put(ScaleConstants.TURNO_ESCALADO, v.getText().toString());
		v = (TextView)row.getChildAt(10);
		map.put(ScaleConstants.HORARIO_FINAL, v.getText().toString());
		v = (TextView)row.getChildAt(11);
		map.put(ScaleConstants.EMT_CODIGO, v.getText().toString());
		
		// starts the exit scale activity
		Intent intent = new Intent();
		intent = new Intent(getApplicationContext(),ExitScaleActivity.class);
		Bundle bundle = new Bundle();
		bundle.putSerializable(ScaleConstants.PARAMETROS, map);
		intent.putExtras(bundle);
		startActivityForResult(intent,1);
	}
	
	/**
	 * <p>
	 * Call the web service grava real method, used when the exit scaled is confirmed 
	 * </p>
	 * 
	 * @param currentDate - Current date as string on format yyyy-MM-dd
	 * @param row - TableRow holding the exit scale data
	 * 
	 * @return - Return string indicating the operation status
	 */
	private String callGravaReal(String currentDate, TableRow row){
		HashMap<String, Object> parameters = new HashMap<String, Object>(); 
		
		/*HorarioInicioReal: 	
			VeiculoIdReal: 	
			CodigoMotoristaReal: 	
			CodigoCobradorReal: 	
			Observacoes: 	
			EscalaMatriz: 	
			Tabela: 	
			Sequencial:*/
		
		TextView v = (TextView)row.getChildAt(0);
		parameters.put("HorarioInicioReal", currentDate+"T"+v.getText().toString()+":00Z");
		v = (TextView)row.getChildAt(1);
		parameters.put("VeiculoIdReal", this.getIdVeiculoByCodigo(v.getText().toString()));
		v = (TextView)row.getChildAt(2);
		parameters.put("CodigoMotoristaReal", v.getText().toString());
		v = (TextView)row.getChildAt(4);
		parameters.put("CodigoCobradorReal", v.getText().toString());
		parameters.put("Observacoes", " ");
		v = (TextView)row.getChildAt(11);
		parameters.put("EscalaMatriz", v.getText().toString());
		v = (TextView)row.getChildAt(6);
		parameters.put("Tabela", v.getText().toString());
		v = (TextView)row.getChildAt(8);
		parameters.put("Sequencial", v.getText().toString());
		
		Log.d("TrueMobile", "HorarioInicioReal: " + parameters.get("HorarioInicioReal"));
		Log.d("TrueMobile", "VeiculoIdReal: " + parameters.get("VeiculoIdReal"));
		Log.d("TrueMobile", "CodigoMotoristaReal: " + parameters.get("CodigoMotoristaReal"));
		Log.d("TrueMobile", "CodigoCobradorReal: " + parameters.get("CodigoCobradorReal"));
		Log.d("TrueMobile", "Observacoes: " + parameters.get("Observacoes"));
		Log.d("TrueMobile", "EscalaMatriz: " + parameters.get("EscalaMatriz"));
		Log.d("TrueMobile", "Tabela: " + parameters.get("Tabela"));
		Log.d("TrueMobile", "Sequencial: " + parameters.get("Sequencial"));
		
		String result = "";
		
		try {
			result = Connection.getSetData("GravaReal", "http://tempuri.org/GravaReal", parameters, this);
			Log.d("TrueMobile", "GravaReal status: " + result);
			if(result.equalsIgnoreCase("OK")){
				Treatment.toastMessage(this, getString(R.string.msg_confirm_exit_scale));
				ScalesModifiedActivity.needToRefresh = true;
			}
		} catch (Throwable e) {
			Log.d("TrueMobile", "setExitReplacement erro: " + e.toString());
			Treatment.toastMessage(this, getString(R.string.msg_error_exit_Scale) + e);
		}
		
		return result;
	}
	
	@Override
	protected Dialog onCreateDialog(int id) {
		Dialog dialog = null;
		switch (id) {
		   case EXIT_SCALE_ACTION_DIALOG_ID:
			   dialog = new Dialog(this);
			   dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
	  		   LayoutInflater inflater = LayoutInflater.from(this);
	  		   View layout = inflater.inflate(R.layout.exit_scale_dialog,
	  					(ViewGroup) dialog.findViewById(R.id.layout_root));
	  		   dialog.setTitle(getString(R.string.choose_option));
	  		   dialog.setContentView(layout);
	  		
	  		   
	  		   /* defines the dialog's buttons actions */
	  		   confirmBt = (Button) dialog.findViewById(R.id.confirmarBt);
	 		   cancelBt = (Button) dialog.findViewById(R.id.cancelBt);
	 		   checkExitScale = (CheckBox) dialog.findViewById(R.id.checkExitScale);
	 		   
	 		   final String currentDate = 
	 			   this.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF,
	 					   Context.MODE_PRIVATE).getString(ScaleConstants.DATE_FLD, "");
	 		   
	 		   confirmBt.setOnClickListener(new OnClickListener() {
		 			 
		 			 @Override
		 			 public void onClick(View v) {
		 				if(checkExitScale.isChecked()){
		 					callEditActivity(selectedRow);
		 					removeDialog(EXIT_SCALE_ACTION_DIALOG_ID);
		 				} else {
		 					String result = callGravaReal(currentDate, selectedRow);
		 					removeDialog(EXIT_SCALE_ACTION_DIALOG_ID);
		 					if(result.equalsIgnoreCase("OK")){
		 						mainProcessingRestart();
		 					}
		 				}
		 			 }
		 	   });
	 		   
	 		   cancelBt.setOnClickListener(new OnClickListener() {
	 			 
	 			 @Override
	 			 public void onClick(View v) {
	 				removeDialog(EXIT_SCALE_ACTION_DIALOG_ID);
	 			 }
	 		   });
	  		   
		       break;
		}
		
		return dialog;
	}
	
	/**
	 * <p>
	 *  Retrieves a vehicle ID by its codigo
	 * </p>
	 * 
	 * @param codVeic - Vehicle's code
	 * @return - Vehicle's ID
	 */
	private String getIdVeiculoByCodigo(String codVeic){
		String veicID = "";
		
		HashMap<String, Object> parameters = new HashMap<String, Object>();
		//params
		parameters.put("codigo", codVeic);
		
		try {
			veicID = Connection.getSetData("GetIdVeiculoByCodigo", "http://tempuri.org/GetIdVeiculoByCodigo", parameters, this);
		} catch (Throwable e) {
			Treatment.toastMessage(this, getString(R.string.msg_timeout));
		}
		
		Log.d("TrueMobile", "veiculo ID is: " + veicID);
		
		return veicID;
	}
	
	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);
		
		if(resultCode == RESULT_OK){
			mainProcessingRestart();
			ScalesModifiedActivity.needToRefresh = true; 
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