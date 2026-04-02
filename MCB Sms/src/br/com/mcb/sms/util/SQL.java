package br.com.mcb.sms.util;

public class SQL {
	public static final int DBVERSION = 1;
	public static final String DBNAME = "MCB_SMS.db";
	public static final String CLIENTE_COL_NOME = "NOME";
	public static final String CLIENTE_COL_CELULAR = "CELULAR";
	public static final String OC_COL_ID_CLIENTE = "ID_CLIENTE";
	public static final String OC_COL_MENSAGEM = "MENSAGEM";
	
	public static String TABLE_OC = "OC";
	
	public static final String CREATE_OC = 
			"CREATE TABLE IF NOT EXISTS [OC] ("+
			"[ID] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,"+ 
			"[MENSAGEM] VARCHAR(255),"+
			"[ID_CLIENTE] INTEGER REFERENCES [CLIENTE]([ID]) ON DELETE CASCADE ON UPDATE CASCADE);";
	
	public static final String GET_OC_ALL = 
			"SELECT OC.ID, OC.[MENSAGEM], OC.[ID_CLIENTE],"+ 
			"CLIENTE.[NOME], CLIENTE.[CELULAR] FROM OC "+
			"INNER JOIN CLIENTE ON OC.[ID_CLIENTE] = CLIENTE.ID";
	
	public static final String TABLE_CLIENTE = "CLIENTE";
	
	public static final String CREATE_CLIENTE = 
			"CREATE TABLE IF NOT EXISTS [CLIENTE] ("+
			"[ID] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,"+
			"[NOME] VARCHAR(150),"+
			"[CELULAR] VARCHAR(10));";
	
	public static final String GET_CLIENTE = 
			"SELECT ID, NOME, CELULAR "+ 
			"FROM CLIENTE "+
			"WHERE CELULAR = ? " +
			"ORDER BY NOME";
}
