package com.vitison.trumobile.connection;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.TimeoutException;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapPrimitive;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import android.content.Context;
import android.util.Log;

import com.vitson.constants.ScaleConstants;

/**
 * <p>
 *  Class to implement the connection web service
 * </p>
 */
public class Connection {

	private static final String NAMESPACE = "http://tempuri.org/";
	private static String URL = null;
	public static String HOST = null;
	public static int PORT = 0;
	public static Proxy PROXY = null;
	public static HttpTransportSE aht;
	
	/**
	 * <p>
	 *  Load data web service
	 * </p>
	 * 
	 * @param methodName
	 * @param soapAction
	 * @param parameters
	 * @param urlLogin
	 * @param con
	 * @return
	 * @throws Throwable
	 * @throws TimeoutException
	 */
	public static Vector<HashMap<String, Object>> loadDataWs(String methodName,
			String soapAction, HashMap<String, Object> parameters, Context context) {

		Vector<HashMap<String, Object>> result = new Vector<HashMap<String, Object>>();

		SoapObject request = new SoapObject(NAMESPACE, methodName);

		// define parametros da chamada ao ws
		if(parameters != null){
			Iterator<String> iterator = parameters.keySet().iterator();
	
			while (iterator.hasNext()) {
				String key = (String) iterator.next();
				request.addProperty(key, parameters.get(key));
			}
		}

		SoapSerializationEnvelope soapEnvelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
		soapEnvelope.bodyOut = request;
		soapEnvelope.dotNet = true;
		soapEnvelope.setOutputSoapObject(request);
		
		URL = context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getString("prefs_custom_ip","");
		
		//Verifying if exists some proxy
		if(context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getBoolean("prefs_use_custom_proxy", false)){
			HOST = context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getString("prefs_custom_proxy", "");
			PORT = Integer.parseInt(context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getString("prefs_custom_proxy_port","0"));
			PROXY = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(HOST, PORT));
			aht = new HttpTransportSE(PROXY, URL);
			
		} else{
			aht = new HttpTransportSE(URL);
		}

		//Connecting web service
		try {
			aht.call(soapAction, soapEnvelope);
			SoapObject resultSoap = (SoapObject) soapEnvelope.getResponse();

			SoapObject resultSoapContent = (SoapObject) resultSoap.getProperty(1);

			SoapObject documentElement = (SoapObject) resultSoapContent.getProperty("DocumentElement");

			int docElementCount = documentElement.getPropertyCount();

			for (int i = 0; i < docElementCount; i++) {

				SoapObject element = (SoapObject) documentElement.getProperty(i);

				int elementCount = element.getPropertyCount();

				HashMap<String, Object> map = new HashMap<String, Object>();

				for (int j = 0; j < elementCount; j++) {
					PropertyInfo info = new PropertyInfo();
					element.getPropertyInfo(j, info);
					map.put(info.getName(), element.getProperty(info.getName()));
				}
				result.add(map);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	/**
	 * <p>
	 *  Login Web Service
	 * </p>
	 * 
	 * @param methodName
	 * @param soapAction
	 * @param parameters
	 * @param urlLogin
	 * @param con
	 * @return
	 * @throws Throwable
	 * @throws TimeoutException
	 */
	public static String loginWs(String methodName, String soapAction,
			HashMap<String, Object> parameters, String urlLogin, Context context)
			throws Throwable ,TimeoutException{

		SoapObject request = new SoapObject(NAMESPACE, methodName);

		Iterator<String> iterator = parameters.keySet().iterator();

		while (iterator.hasNext()) {
			String key = (String) iterator.next();
			request.addProperty(key, parameters.get(key));
		}

		SoapSerializationEnvelope soapEnvelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
		soapEnvelope.dotNet = true;
		soapEnvelope.setOutputSoapObject(request);
		
		//Verifying if exists some proxy
		if(context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getBoolean("prefs_use_custom_proxy", false)){
			HOST = context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getString("prefs_custom_proxy", "");
			PORT = Integer.parseInt(context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getString("prefs_custom_proxy_port","0"));
			PROXY = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(HOST, PORT));
			aht = new HttpTransportSE(PROXY, urlLogin);

		} else {
			aht = new HttpTransportSE(urlLogin);
		}
 
		//Connecting web service
		try {
			Log.d("TrueMobile", "about to call login!");
			aht.call(soapAction, soapEnvelope);
		} catch (Throwable e) {
			throw e;
		}
		
		SoapPrimitive resultString = (SoapPrimitive) soapEnvelope.getResponse();
		String resp = resultString.toString();
		return resp;
	}
	
	
	/**
	 * <p>
	 *  Gets and set single data (e.g. set exit scales, getVeicIDByCod)
	 * </p>
	 * 
	 * @param methodName
	 * @param soapAction
	 * @param parameters
	 * @param urlLogin
	 * @param con
	 * @return
	 * @throws Throwable
	 * @throws TimeoutException
	 */
	public static String getSetData(String methodName, String soapAction,
			                          HashMap<String, Object> parameters, Context context) throws Throwable {

		SoapObject request = new SoapObject(NAMESPACE, methodName);

		Iterator<String> iterator = parameters.keySet().iterator();

		while (iterator.hasNext()) {
			String key = (String) iterator.next();
			request.addProperty(key, parameters.get(key));
		}

		SoapSerializationEnvelope soapEnvelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
		soapEnvelope.dotNet = true;
		soapEnvelope.setOutputSoapObject(request);
		
		URL = context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getString("prefs_custom_ip","");
		
		//Verifying if exists some proxy
		if(context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getBoolean("prefs_use_custom_proxy", false)){
			HOST = context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getString("prefs_custom_proxy", "");
			PORT = Integer.parseInt(context.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getString("prefs_custom_proxy_port","0"));
			PROXY = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(HOST, PORT));
			aht = new HttpTransportSE(PROXY, URL);
	
		} else {
			aht = new HttpTransportSE(URL);
		}
 
		//Connecting web service
		try {
			aht.call(soapAction, soapEnvelope);
		} catch (Throwable e) {
			throw e;
		}
		
		SoapPrimitive resultString = (SoapPrimitive) soapEnvelope.getResponse();
		String resp = resultString.toString();
		return resp;
	}
}