package com.vitison.util;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * <p>
 *  Class to implement date format util
 * </p>
 */
public class DateFormatUtil {

	/**
	 * <pre>
	 * dd/MM/yyyy HH:mm:ss
	 * </pre>
	 */
	public static final String FORMAT_DEFAULT = "dd/MM/yyyy HH:mm:ss";

	/**
	 * <pre>
	 * yyyy-MM-dd'T'HH:mm:ss
	 * </pre>
	 */
	public static final String FORMAT_FULL_GENERIC = "yyyy-MM-dd'T'HH:mm:ss";
	public static final String FORMAT_FULL_SCALE = "yyyy-MM-dd";
	public static final String FORMAT_NORMAL_SCALE = "dd-MM-yyyy";
	public static final String FORMAT_DATE_CALENDAR = "MM /dd /YYYY";
	
	/**
	 * <pre>
	 * yyyy-MM-dd'T'HH:mm:ss
	 * </pre>
	 */
	public static final String FORMAT_CMIS_SQL = "yyyy-MM-dd'T'HH:mm:ss'Z'";
	public static final String FORMAT_TIME_DEFAULT = "HH:mm";

	/**
	 * Converte uma String para um objeto Date no formato passado por parametro.
	 * ex:
	 * String dataStr = "2011-05-16T09:17:02.663Z";
	 * Date date = formataString2Date(dataStr, FORMAT_CMIS_SQL);
	 * 
	 * @param data
	 * @param formato
	 * @return Date 
	 * @throws Exception
	 */
	public static Date formatString2Date(String data, String formato) {
		if (data == null || data.equals(""))
			return null;

		Date date = null;
		try {
			DateFormat formatter = new SimpleDateFormat(formato);
			date = (java.util.Date) formatter.parse(data);
		} catch (ParseException e) {
			System.out.println(e.getMessage());
		}
		return date;
	}

	/**
	 * Converte um objeto Date para String no formato passado por parametro.
	 * ex:
	 * Date date = new Date();
	 * String str = formataDate2String(date, FORMAT_DEFAULT);
	 * 
	 * @param data
	 * @param formato
	 * @return String
	 * @throws Exception
	 */
	public static String formatDate2String(Date data, String formato) {
		if (data == null || data.equals(""))
			return null;
		String date = null;
		DateFormat formatter = new SimpleDateFormat(formato);
		date = formatter.format(data);
		return date;
	}
}