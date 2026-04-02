package com.vitison.trumobile;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

import android.app.ProgressDialog;
import android.os.Bundle;

import com.vitson.constants.ScaleConstants;

/**
 * <p>
 * Class that represents an activity that displays its information as a paginated table
 * </p>
 */
public abstract class ScaleTableActivity extends PaginatorActivity  {
	
	protected static final String METHOD_NAME = "GetSaidas";

	protected static final String SOAP_ACTION = "http://tempuri.org/GetSaidas";
	
	protected String garage;
	protected ProgressDialog myProgressDialog = null;
	protected ProgressDialog loadingDialog = null;
	

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.list_scales);
		mainProcessing();
	}
	
	// progress dialog
	protected void mainProcessing() {
		myProgressDialog = ProgressDialog.show(this,
				getString(R.string.msg_waiting), getString(R.string.msg_load_data), true, true);
		Thread thread = new Thread("Loading") {
			public void run() {
				recoverWs(null, null);
				myProgressDialog.dismiss();
			}
		};
		thread.start();
	}
	
	// restart
	protected void mainProcessingRestart() {
		setContentView(R.layout.list_scales);
		loadingDialog = ProgressDialog.show(this,
				getString(R.string.msg_waiting), getString(R.string.msg_load_data), true, true);
		Thread thread = new Thread("Loading") {
			public void run() {
				recoverWs(null, null);
				loadingDialog.dismiss();
			}
		};
		thread.start();
	}
	
	/**
	 * <p>
	 *  Performs a search on the ws accordingly to a specified filter
	 * </p>
	 * 
	 * @param filter - Search's filtering
	 * @param filterType - Filter's type
	 */
	protected void filteringSearch(final String filter, final String filterType) {
		setContentView(R.layout.list_scales);
		myProgressDialog = ProgressDialog.show(this,
				getString(R.string.msg_waiting), getString(R.string.msg_searching), true);
		Thread thread = new Thread("Background2") {
			public void run() {
				recoverWs(filter, filterType);
				myProgressDialog.dismiss();
			}
		};
		thread.start();
	}
	
	/**
	 * <p>
	 *  Filter data given a specified filter
	 * </p>
	 * 
	 * @param data - Data to be filtered
	 * @param filter - Specified filter
	 * @param filterType - Filter's type
	 * 
	 * @return - Filtered data
	 */
	protected Vector<HashMap<String, Object>> filterResult(Vector<HashMap<String, Object>> data, String filter, String filterType){
		Vector<HashMap<String, Object>> result = new Vector<HashMap<String, Object>>();
		if(filter != null && filter.trim().length() > 0){
		   if(data != null){
		      for (Iterator<HashMap<String, Object>> iterator = data.iterator(); iterator.hasNext();) {
			      HashMap<String, Object> map = iterator.next();
			      if(filterType.equalsIgnoreCase("Nome")){
				      if((map.get(ScaleConstants.EPG_NOMEMOT_ESCALADO) != null && map.get(ScaleConstants.EPG_NOMEMOT_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase())) 
							   || (map.get(ScaleConstants.EPG_NOMECOB_ESCALADO) != null && map.get(ScaleConstants.EPG_NOMECOB_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase()))){
						   result.add(map);
					   }
			      } else if(filterType.equalsIgnoreCase("Matricula")){ 
			    	  if((map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO) != null && map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase())) 
							   || (map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO) != null && map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase()))){
						   result.add(map);
					   }
			      }  else if(filterType.equalsIgnoreCase("Veiculo")){ 
			    	  if(map.get(ScaleConstants.VEI_CODIGO_ESCALADO) != null && map.get(ScaleConstants.VEI_CODIGO_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase())){
			    		  result.add(map);
			    	  }
			      }  else if(filterType.equalsIgnoreCase("Todos")){ 
			    	  if((map.get(ScaleConstants.EPG_NOMEMOT_ESCALADO) != null && map.get(ScaleConstants.EPG_NOMEMOT_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase())) 
							   || (map.get(ScaleConstants.EPG_NOMECOB_ESCALADO) != null && map.get(ScaleConstants.EPG_NOMECOB_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase()))
							   || (map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO) != null && map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase())) 
							   || (map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO) != null && map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase()))
							   || (map.get(ScaleConstants.VEI_CODIGO_ESCALADO) != null && map.get(ScaleConstants.VEI_CODIGO_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase()))){
			    		  result.add(map);
			    	  }
			      }
			   } 
		    }
		} else {
			result = data;
		}
		
		return result;
	}
	
	/**
	 * <p>
	 * Gets the table data
	 * </p>
	 * 
	 * @param filter - Data's filter
	 */
	protected abstract void recoverWs(String filter, String filterType);
	
	/**
	 * <p>
	 * Loads a page in the table
	 * </p>
	 * 
	 * @param data - Table page's data
	 */
	protected abstract void loadPage(Vector<HashMap<String, Object>> data);

}