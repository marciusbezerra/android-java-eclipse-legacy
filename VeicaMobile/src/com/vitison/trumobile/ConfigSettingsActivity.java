package com.vitison.trumobile;

import java.util.HashMap;
import java.util.Vector;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.preference.CheckBoxPreference;  
import android.preference.EditTextPreference;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceActivity;

import com.vitison.trumobile.connection.CallWSWrapper;
import com.vitison.trumobile.connection.Treatment;
import com.vitson.constants.ScaleConstants;

/**
 * <p>
 *  Class to represents the configuration settings of the application
 * </p>
 */
public class ConfigSettingsActivity extends PreferenceActivity {
	
	private CheckBoxPreference checkReplacement;
	private EditTextPreference garage;
	private ListPreference pageSize;
	private ListPreference defaultMotiv;
	private ListPreference defaultLocal;
	private ListPreference defaultOccur;
	private ListPreference defaultAcaoEscalado;
	private ListPreference defaultAcaoSubst;
	
	private SharedPreferences prefs;
	
	private Handler handler = new Handler(){

		@Override
		public void handleMessage(Message msg) {
			super.handleMessage(msg);
			if(msg.what == 100) {
				Treatment.toastMessage(getApplicationContext(), getString(R.string.msg_timeout));
			} else if(msg.what == 200) {
				defaultMotiv.setEntries((CharSequence[])msg.obj);
				defaultMotiv.setEntryValues((CharSequence[])msg.obj);
				
				String value = prefs.getString(ScaleConstants.DEFAULT_MOTIV_PREF_ID, "");
				if(!value.equals("")){
					defaultMotiv.setValue(value);
				}
				
			} else if(msg.what == 300) {
				defaultLocal.setEntries((CharSequence[])msg.obj);
				defaultLocal.setEntryValues((CharSequence[])msg.obj);
				
				String value = prefs.getString(ScaleConstants.DEFAULT_LOCAL_PREF_ID, "");
				if(!value.equals("")){
					defaultLocal.setValue(value);
				}
				
			} else if(msg.what == 400) {
				defaultOccur.setEntries((CharSequence[])msg.obj);
				defaultOccur.setEntryValues((CharSequence[])msg.obj);
				
				String value = prefs.getString(ScaleConstants.DEFAULT_TYPE_OCCUR_PREF_ID, "");
				if(!value.equals("")){
					defaultOccur.setValue(value);
				}
			}
		}
	};
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		
		prefs = getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, MODE_PRIVATE);
		addPreferencesFromResource(R.layout.config_settings);
		
		checkReplacement = (CheckBoxPreference) findPreference("validate_change");  
		checkReplacement.setOnPreferenceChangeListener(checkReplacamentChangeListener); 
		
		garage = (EditTextPreference) findPreference("garage");
		garage.setOnPreferenceChangeListener(customGarageTextListener);
		garage.setSummary(prefs.getString(ScaleConstants.GARAGE_PREF_ID, this.getResources().getString(R.string.garagem)));
		
		pageSize = (ListPreference) findPreference("pagesize"); 
		pageSize.setOnPreferenceChangeListener(pageSizeChangeListener);
		pageSize.setSummary(prefs.getString(ScaleConstants.PAGE_SIZE_PREF_ID, pageSize.getEntry().toString()));
		
		defaultMotiv = (ListPreference) findPreference("defaultMotiv");
		defaultMotiv.setOnPreferenceChangeListener(defaultMotivChangeListener);
		defaultMotiv.setSummary(prefs.getString(ScaleConstants.DEFAULT_MOTIV_PREF_ID, ""));
		
		defaultLocal = (ListPreference) findPreference("defaultLocal");
		defaultLocal.setOnPreferenceChangeListener(defaultLocalChangeListener);
		defaultLocal.setSummary(prefs.getString(ScaleConstants.DEFAULT_LOCAL_PREF_ID, ""));
		
		defaultOccur = (ListPreference) findPreference("defaultOccur");
		defaultOccur.setOnPreferenceChangeListener(defaultOccurChangeListener);
		defaultOccur.setSummary(prefs.getString(ScaleConstants.DEFAULT_TYPE_OCCUR_PREF_ID, ""));
		
		defaultAcaoEscalado = (ListPreference) findPreference("ActionScalepattern");
		defaultAcaoEscalado.setOnPreferenceChangeListener(acaoEscaladoChangeListener);
		defaultAcaoEscalado.setSummary(prefs.getString(ScaleConstants.DEFAULT_ACAO_ESCALADO_LABEL_PREF_ID, ""));
		
		defaultAcaoSubst = (ListPreference) findPreference("actionchangepattern");
		defaultAcaoSubst.setOnPreferenceChangeListener(acaoSubstChangeListener);
		defaultAcaoSubst.setSummary(prefs.getString(ScaleConstants.DEFAULT_ACAO_SUBST_LABEL_PREF_ID, ""));
		
		this.loadWSData();
	}
	
	/**
	 * <p>
	 *  Load web service data regaring the preferences for default motiv, local and occurrence type
	 * </p>
	 */
	private void loadWSData(){
		final ProgressDialog progressDialog = ProgressDialog.show(this,
				getString(R.string.msg_waiting), getString(R.string.msg_load_data), true, true);
		Thread thread = new Thread("ConfLoader") {
			public void run() {
				/* popula motivos */
				Vector<HashMap<String, Object>> dataVec = null;
				try{
					dataVec = CallWSWrapper.getMotivos(ConfigSettingsActivity.this);
				} catch (Throwable e) {
					handler.sendEmptyMessage(100);
				}
				
				CharSequence[] values = new CharSequence[dataVec.size()];
				
				for(int i=0; i<dataVec.size(); i++){
					values[i] = dataVec.elementAt(i).get(ScaleConstants.NOME_FLD).toString();
				}
				
				Message msg = new Message();
				msg.what = 200;
				msg.obj = values;
				handler.sendMessage(msg);
				
				/* popula locais */
				try{
					dataVec = CallWSWrapper.getLocais(ConfigSettingsActivity.this);
				} catch (Throwable e) {
					handler.sendEmptyMessage(100);
				}
				
				values = new CharSequence[dataVec.size()];
				
				for(int i=0; i<dataVec.size(); i++){
					values[i] = dataVec.elementAt(i).get(ScaleConstants.NOME_FLD).toString();
				}
				
				msg = new Message();
				msg.what = 300;
				msg.obj = values;
				handler.sendMessage(msg);
				
				/* popula tipos ocorrencias */
				try{
					dataVec = CallWSWrapper.getTipoOcorrencias(ConfigSettingsActivity.this);
				} catch (Throwable e) {
					handler.sendEmptyMessage(100);
				}
				
				values = new CharSequence[dataVec.size()];
				
				for(int i=0; i<dataVec.size(); i++){
					values[i] = dataVec.elementAt(i).get(ScaleConstants.NOME_FLD).toString();
				}
				
				msg = new Message();
				msg.what = 400;
				msg.obj = values;
				handler.sendMessage(msg);
				
				progressDialog.dismiss();
			}
		};
		
		thread.start();
	}
	
	 /** listener for check replacement preference changing */  
	private Preference.OnPreferenceChangeListener checkReplacamentChangeListener = new Preference.OnPreferenceChangeListener() {  
		public boolean onPreferenceChange(Preference preference, Object newValue) {  
			Editor editor = prefs.edit();  
			editor.putString(ScaleConstants.CHECK_REPLACEMENT_PREF, newValue.toString());  
	        editor.commit();  
	        return true;  
		}  
	};  
	
	/** listener for garage preference changing */
	private Preference.OnPreferenceChangeListener customGarageTextListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString(ScaleConstants.GARAGE_PREF_ID, newValue.toString());
			editor.commit();
			
			garage.setSummary(newValue.toString());
			
			ScalesTodayActivity.getInstance().mainProcessingRestart();
			return true;
		}
	};
	
	/** listener for page size preference changing */
	private Preference.OnPreferenceChangeListener pageSizeChangeListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString(ScaleConstants.PAGE_SIZE_PREF_ID, newValue.toString());
			editor.commit();
			
			pageSize.setSummary(newValue.toString());
			
			HomeActivity.getInstance().refreshCurrentTab();
			return true;
		}
	};
	
	/** listener for default motiv preference changing */
	private Preference.OnPreferenceChangeListener defaultMotivChangeListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString(ScaleConstants.DEFAULT_MOTIV_PREF_ID, newValue.toString());
			editor.commit();
			
			defaultMotiv.setSummary(newValue.toString());
			
			return true;
		}
	};
	
	/** listener for default local preference changing */
	private Preference.OnPreferenceChangeListener defaultLocalChangeListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString(ScaleConstants.DEFAULT_LOCAL_PREF_ID, newValue.toString());
			editor.commit();
			
			defaultLocal.setSummary(newValue.toString());
			
			return true;
		}
	};
	
	/** listener for default type of occurrence preference changing */
	private Preference.OnPreferenceChangeListener defaultOccurChangeListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString(ScaleConstants.DEFAULT_TYPE_OCCUR_PREF_ID, newValue.toString());
			editor.commit();
			
			defaultOccur.setSummary(newValue.toString());
			
			return true;
		}
	};
	
	/** listener for default type of occurrence preference changing */
	private Preference.OnPreferenceChangeListener acaoEscaladoChangeListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString(ScaleConstants.DEFAULT_ACAO_ESCALADO_PREF_ID, newValue.toString());
			
			CharSequence[] values = defaultAcaoEscalado.getEntryValues();
			CharSequence[] entries = defaultAcaoEscalado.getEntries();
			
			for(int i=0;i<values.length;i++){
				if(values[i].toString().equals(newValue.toString())){
					editor.putString(ScaleConstants.DEFAULT_ACAO_ESCALADO_LABEL_PREF_ID, entries[i].toString());
					break;
				}
			}
			
			editor.commit();
			
			defaultAcaoEscalado.setSummary(prefs.getString(ScaleConstants.DEFAULT_ACAO_ESCALADO_LABEL_PREF_ID, ""));
			
			return true;
		}
	};
	
	/** listener for default type of occurrence preference changing */
	private Preference.OnPreferenceChangeListener acaoSubstChangeListener = new Preference.OnPreferenceChangeListener() {
		public boolean onPreferenceChange(Preference preference, Object newValue) {
			Editor editor = prefs.edit();
			editor.putString(ScaleConstants.DEFAULT_ACAO_SUBST_PREF_ID, newValue.toString());
			
			CharSequence[] values = defaultAcaoSubst.getEntryValues();
			CharSequence[] entries = defaultAcaoSubst.getEntries();
			
			for(int i=0;i<values.length;i++){
				if(values[i].toString().equals(newValue.toString())){
					editor.putString(ScaleConstants.DEFAULT_ACAO_SUBST_LABEL_PREF_ID, entries[i].toString());
					break;
				}
			}
			
			editor.commit();
			
			defaultAcaoSubst.setSummary(prefs.getString(ScaleConstants.DEFAULT_ACAO_SUBST_LABEL_PREF_ID, ""));
			
			return true;
		}
	};
}	