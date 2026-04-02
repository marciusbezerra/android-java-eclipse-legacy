package br.com.mcb.sms.service;

import android.content.Context;

public class DB {
	
	private static Database instance;

	public static Database getIntance(Context context) {
		if (instance == null) 
			instance = new Database(context);
		return instance;
	}

}
