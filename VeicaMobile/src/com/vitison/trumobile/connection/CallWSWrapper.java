package com.vitison.trumobile.connection;

import java.util.HashMap;
import java.util.Vector;

import android.content.Context;
import android.util.Log;

import com.vitison.trumobile.PaginatorActivity;
import com.vitison.trumobile.R;
import com.vitson.constants.ScaleConstants;


/**
 * <p>
 *  Class responsible to implement all web service callable methods
 * </p>
 */
public class CallWSWrapper {
	
	
	/**
	 * <p>
	 * Get motivos from the web service
	 * </p>
	 * 
	 * return - Vector with all motivos information
	 */
	public static Vector<HashMap<String, Object>> getMotivos(Context context) throws Throwable {
		Vector<HashMap<String, Object>> vec = new Vector<HashMap<String,Object>>();
		try {
			vec = Connection.loadDataWs("GetMotivos", "http://tempuri.org/GetMotivos", null, context);
		} catch (Throwable e) {
			throw e;
		}
		
		return vec;
	}
	
	/**
	 * <p>
	 * Get locais from the web service
	 * </p>
	 * 
	 * return - Vector with all locais information
	 */
	public static Vector<HashMap<String, Object>> getLocais(Context context) throws Throwable {
		Vector<HashMap<String, Object>> vec = new Vector<HashMap<String,Object>>();
		try {
			vec = Connection.loadDataWs("GetLocais", "http://tempuri.org/GetLocais", null, context);
		} catch (Throwable e) {
			throw e;
		}
		
		return vec;
	}
	
	/**
	 * <p>
	 * Get tipo de ocorr�ncias from the web service
	 * </p>
	 * 
	 * return - Vector with all tipo de ocorrencias information
	 */
	public static Vector<HashMap<String, Object>> getTipoOcorrencias(Context context) throws Throwable {
		Vector<HashMap<String, Object>> vec = new Vector<HashMap<String,Object>>();
		try {
			vec = Connection.loadDataWs("GetTipOcorrencias", "http://tempuri.org/GetTipOcorrencias", null, context);
		} catch (Throwable e) {
			throw e;
		}
		
		return vec;
	}
	
	/**
	 * <p>
	 * Searches the WS for all set exits not modified 
	 * </p>
	 * 
	 * @return - All non modified exits
	 */
	public static Vector<HashMap<String, Object>> getSaidas(Context context){
		String garage = ((PaginatorActivity) context).prefs.getString(ScaleConstants.GARAGE_PREF_ID, "0001");
		
		HashMap<String, Object> parameters = new HashMap<String, Object>();
		//params
		parameters.put("saiu", context.getString(R.string.saiutoday));
		parameters.put("garagem", garage);
		parameters.put("data", com.vitison.trumobile.HomeActivity.date);
		//connecting webservice
		Vector<HashMap<String, Object>> result = Connection.loadDataWs("GetSaidas", "http://tempuri.org/GetSaidas", parameters, context);
		
		return result;
	}
	
	/**
	 * <p>
	 *  Retrieves a vehicle ID by its codigo
	 * </p>
	 * 
	 * @param codVeic - Vehicle's code
	 * @return - Vehicle's ID
	 */
	public static String getIdVeiculoByCodigo(String codVeic, Context context){
		String veicID = "";
		
		HashMap<String, Object> parameters = new HashMap<String, Object>();
		//params
		parameters.put("codigo", codVeic);
		
		try {
			veicID = Connection.getSetData("GetIdVeiculoByCodigo", "http://tempuri.org/GetIdVeiculoByCodigo", parameters, context);
		} catch (Throwable e) {
			Treatment.toastMessage(context, "tempo de conexao esgotado");
		}
		
		Log.d("TrueMobile", "veiculo ID is: " + veicID);
		
		return veicID;
	}
}