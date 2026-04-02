package com.vitison.trumobile;

import java.util.Calendar;
import java.util.Date;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TabActivity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TabHost;
import android.widget.TabHost.OnTabChangeListener;
import android.widget.TabHost.TabSpec;
import android.widget.TextView;

import com.vitison.trumobile.connection.Treatment;
import com.vitson.constants.ScaleConstants;

/**
 * <p>
 *  Class to implement the Home Screen
 * </p>
 */
public class HomeActivity extends TabActivity {

	private TabHost truMobileTab;
	private final int TAB_SCALES = 0;
	private final int TAB_SCALESMODIFIED = 1;
	
	private TextView dateText;
	private EditText search;
	private Button searchBt;
	private Button cancelBt;
	private Button previoustBt;
	private Button nextBt;
	private Button firstPageBt;
	private Button lastPagetBt;
	private TextView resultsLbl;
	private static HomeActivity instance;
	private ImageView searchView;
	private Dialog currentDialog;
	private Spinner filteringType;
	
    static final int DATE_DIALOG_ID = 0;
    static final int SEARCH_DIALOG_ID = 1;
    
    public static String date;
    private SharedPreferences prefs;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.home);
		instance = this;

		setupTruMobileTab();
		//set tabs
		setupTab(new TextView(this), getString(R.string.tab1), new Intent().setClass(this, ScalesTodayActivity.class));
		setupTab(new TextView(this), getString(R.string.tab2), new Intent().setClass(this, ScalesModifiedActivity.class));
		
		//new date
		 Date d = new Date();
		//set date on display
		 dateText = (TextView)findViewById(R.id.dateDisplay);
		 dateText.setText(com.vitison.util.DateFormatUtil.formatDate2String(d, com.vitison.util.DateFormatUtil.FORMAT_FULL_SCALE));
		 
		 //converting date for string, for setting in scalestoday and scalesmodified
		 date = dateText.getText().toString();
		 prefs = getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, MODE_PRIVATE);
		 
		 // saving setDate on shared preferences // TODO best way ?
		 Editor editor = prefs.edit();
		 editor.putString(ScaleConstants.DATE_FLD, date);
		 editor.commit();
		 
		 //set date on display
		 dateText.setText(com.vitison.util.DateFormatUtil.formatDate2String(d, com.vitison.util.DateFormatUtil.FORMAT_NORMAL_SCALE));
		 
		 resultsLbl = (TextView) findViewById(R.id.results);
		 previoustBt = (Button) findViewById(R.id.btn_previous);
		 nextBt = (Button) findViewById(R.id.btn_next);
		 previoustBt.setEnabled(false);
		 nextBt.setEnabled(false);
		 nextBt.setTextColor(Color.rgb(49, 48, 49));
		 previoustBt.setTextColor(Color.rgb(49, 48, 49));
		 firstPageBt = (Button) findViewById(R.id.btn_first_page);
		 lastPagetBt = (Button) findViewById(R.id.btn_last_page);
		 firstPageBt.setEnabled(false);
		 lastPagetBt.setEnabled(false);
		 firstPageBt.setTextColor(Color.rgb(49, 48, 49));
		 lastPagetBt.setTextColor(Color.rgb(49, 48, 49));
		 
		 previoustBt.setOnClickListener(new OnClickListener() {
			 
			 @Override
			 public void onClick(View v) {
				int currentTab = truMobileTab.getCurrentTab();
				switch (currentTab) {
				case TAB_SCALES:
					ScalesTodayActivity.getInstance().getPreviousPage();
					refreshPaginateForScaleToday();
					break;
				case TAB_SCALESMODIFIED:
					ScalesModifiedActivity.getInstance().getPreviousPage();
					refreshPaginateForScaleModifed();
					break;
				}
			 }
		 });
		 
		 nextBt.setOnClickListener(new OnClickListener() {
			 
			 @Override
			 public void onClick(View v) {
				int currentTab = truMobileTab.getCurrentTab();
				switch (currentTab) {
				case TAB_SCALES:
					ScalesTodayActivity.getInstance().getNextPage();
					refreshPaginateForScaleToday();
					break;
				case TAB_SCALESMODIFIED:
					ScalesModifiedActivity.getInstance().getNextPage();
					refreshPaginateForScaleModifed();
					break;
				}
			 }
		 });
		 
		 firstPageBt.setOnClickListener(new OnClickListener() {
			 
			 @Override
			 public void onClick(View v) {
				int currentTab = truMobileTab.getCurrentTab();
				switch (currentTab) {
				case TAB_SCALES:
					ScalesTodayActivity.getInstance().loadFirstPage();
					refreshPaginateForScaleToday();
					break;
				case TAB_SCALESMODIFIED:
					ScalesModifiedActivity.getInstance().loadFirstPage();
					refreshPaginateForScaleModifed();
					break;
				}
			 }
		 });
		 
		 lastPagetBt.setOnClickListener(new OnClickListener() {
			 
			 @Override
			 public void onClick(View v) {
				int currentTab = truMobileTab.getCurrentTab();
				switch (currentTab) {
				case TAB_SCALES:
					ScalesTodayActivity.getInstance().loadLastPage();
					refreshPaginateForScaleToday();
					break;
				case TAB_SCALESMODIFIED:
					ScalesModifiedActivity.getInstance().loadLastPage();
					refreshPaginateForScaleModifed();
					break;
				}
			 }
		 });
		 
		 searchView = (ImageView) findViewById(R.id.actionbar_search);
		 searchView.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
			   showDialog(SEARCH_DIALOG_ID);
			}
		 });
		 
		 truMobileTab.setOnTabChangedListener(new OnTabChangeListener() {
			
			@Override
			public void onTabChanged(String tabId) {
				int currentTab = truMobileTab.getCurrentTab();
				switch (currentTab) {
				case TAB_SCALES:
					refreshPaginateForScaleToday();
					break;
				case TAB_SCALESMODIFIED:
					refreshPaginateForScaleModifed();
					break;
				}
			}
		});
	}
	
	/**
	 * <p>
	 * Get the instance of the HomeActivity
	 * </p>
	 * 
	 * @return - HomeActivity's instance
	 */
	public static HomeActivity getInstance() {
		return instance;
	}
	
	/**
	 * <p>
	 *  Refreshes the current tab
	 * </p>
	 */
	public void refreshCurrentTab() {
		//catch the id of tabs for know where the activity be
		int currentTab = truMobileTab.getCurrentTab();
		switch (currentTab) {
		case TAB_SCALES:
			ScalesTodayActivity.getInstance().mainProcessingRestart();
			ScalesModifiedActivity.needToRefresh = true;
			break;
		case TAB_SCALESMODIFIED:
			ScalesModifiedActivity.getInstance().mainProcessingRestart();
			ScalesTodayActivity.needToRefresh = true;
			break;
		}
	}
	
	/**
	 * <p>
	 *  Refreshes tabs used by refresh button
	 * </p>
	 */
	public void refresh(View view) { 
		refreshCurrentTab(); 
	} 
	
	//setup the tabs
	private void setupTruMobileTab() {
		truMobileTab = (TabHost) findViewById(android.R.id.tabhost);
		truMobileTab.setup();
	}

	private void setupTab(final View view, final String tag, Intent intent) {
		View tabview = createTabView(truMobileTab.getContext(), tag);
		TabSpec setContent = truMobileTab.newTabSpec(tag).setIndicator(tabview).setContent(intent);
		truMobileTab.addTab(setContent);
	}

	private static View createTabView(final Context context, final String text) {
		View view = LayoutInflater.from(context).inflate(R.layout.tabs, null);
		TextView tv = (TextView) view.findViewById(R.id.tabsText);
		tv.setText(text);
		tv.setSingleLine();
		return view;
	}

	// Create options menu
	public boolean onCreateOptionsMenu(Menu menu) {
		MenuInflater inflater = getMenuInflater();
		inflater.inflate(R.menu.home, menu);
		return true;
	}

	// Actions to option menu item selected
	public boolean onOptionsItemSelected(MenuItem item) {
		switch (item.getItemId()) {
		
		// Refresh
		case R.id.refresh:
			refreshCurrentTab();
			break;
			
		// Configuration
		case R.id.config:
			Intent config = new Intent(this, ConfigSettingsActivity.class);
			startActivity(config);
			break;
			
		// Logout
		case R.id.logout:
			onDestroy();
			Treatment.toastMessage(getApplicationContext(), getString(R.string.msg_logout));
			Intent refresh = new Intent(this, LoginActivity.class);
			startActivity(refresh);
			this.finish();
			break;
		}
		return true;
	}

	// Create data picker
	public void changeDate(View view) {
		showDialog(DATE_DIALOG_ID);
	}
	
	// Creating dialog for date 
	@Override
	protected Dialog onCreateDialog(int id) {
	   
		switch (id) {
		   case DATE_DIALOG_ID:
				 //catch item calendar year,month and day
				Calendar c = Calendar.getInstance();
				int cyear = c.get(Calendar.YEAR);
				int cmonth = c.get(Calendar.MONTH);
				int cday = c.get(Calendar.DAY_OF_MONTH);
			
				//formating date for webservice
				com.vitison.util.DateFormatUtil.formatDate2String(c.getTime(), com.vitison.util.DateFormatUtil.FORMAT_FULL_SCALE);
				 //set date on display
				 dateText = (TextView)findViewById(R.id.dateDisplay); 
				 dateText.setText(com.vitison.util.DateFormatUtil.formatDate2String(c.getTime(), com.vitison.util.DateFormatUtil.FORMAT_FULL_SCALE));
				 
				 //passing date for params for scalemodified and scalestoday
				 date = dateText.getText().toString();
				 //set date on display
				 dateText.setText(com.vitison.util.DateFormatUtil.formatDate2String(c.getTime(), com.vitison.util.DateFormatUtil.FORMAT_NORMAL_SCALE));
				 currentDialog = new DatePickerDialog(this, mDateSetListener, cyear, cmonth,cday);
				break;
		   case SEARCH_DIALOG_ID:
			   currentDialog = new Dialog(this);
		       currentDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
	  		   LayoutInflater inflater = LayoutInflater.from(this);
	  		   View layout = inflater.inflate(R.layout.search_dialog,
	  					(ViewGroup) currentDialog.findViewById(R.id.layout_root));
	  		   currentDialog.setTitle(getString(R.string.search_driver));
	  		   currentDialog.setContentView(layout);
	  		   
	  		   filteringType = (Spinner) currentDialog.findViewById(R.id.filteringType);
	  		   
	  		   search = (EditText) currentDialog.findViewById(R.id.search);
	  		   
	  		   /* defines action for dialog's search button */
	  		   searchBt = (Button) currentDialog.findViewById(R.id.searchBt);
	  		   searchBt.setOnClickListener(new OnClickListener() {
	  			
	  		   @Override
	  		   public void onClick(View v) {
	  				int currentTab = truMobileTab.getCurrentTab();
	  				switch (currentTab) {
	  				case TAB_SCALES:
	  					ScalesTodayActivity.getInstance().filteringSearch(search.getText().toString().trim(), filteringType.getSelectedItem().toString());
	  					removeDialog(SEARCH_DIALOG_ID);
	  					break;
	  				case TAB_SCALESMODIFIED:
	  					ScalesModifiedActivity.getInstance().filteringSearch(search.getText().toString().trim(), filteringType.getSelectedItem().toString());
	  					removeDialog(SEARCH_DIALOG_ID);
	  					break;
	  				}
	  			}
	  		 });
	  		 
	  		 /* defines action for dialog's cancel button */
	  		 cancelBt = (Button) currentDialog.findViewById(R.id.cancelBt);
	  		 cancelBt.setOnClickListener(new OnClickListener() {
		  			
		  		   @Override
		  		   public void onClick(View v) {
		  			  removeDialog(SEARCH_DIALOG_ID);
		  		   }
		  		 });
	  		 
			 break;
		}
		
		return currentDialog;
	}

	private DatePickerDialog.OnDateSetListener mDateSetListener = new DatePickerDialog.OnDateSetListener() {
		// onDateSet method
		 public void onDateSet(DatePicker view, int year, int monthOfYear,int dayOfMonth) {
			//catch item calendar year,month and day
			 Calendar c = Calendar.getInstance();
			 c.set(Calendar.YEAR, year);
			 c.set(Calendar.MONTH, monthOfYear);
			 c.set(Calendar.DAY_OF_MONTH, dayOfMonth);
			
			 //formating date for webservice
			 com.vitison.util.DateFormatUtil.formatDate2String(c.getTime(), com.vitison.util.DateFormatUtil.FORMAT_FULL_SCALE);
			//set date on display
			 dateText = (TextView)findViewById(R.id.dateDisplay); 
			 dateText.setText(com.vitison.util.DateFormatUtil.formatDate2String(c.getTime(), com.vitison.util.DateFormatUtil.FORMAT_FULL_SCALE));
			//passing date for params for scalemodified and scalestoday
			 date = dateText.getText().toString();
			 
			 // saving setDate on shared preferences // TODO best way ?
			 Editor editor = prefs.edit();
			 editor.putString(ScaleConstants.DATE_FLD, date);
			 editor.commit();
			 
			 //set date on display
			 dateText.setText(com.vitison.util.DateFormatUtil.formatDate2String(c.getTime(), com.vitison.util.DateFormatUtil.FORMAT_NORMAL_SCALE));
			 //call reload
			 refreshCurrentTab();
		 }
	};
	
	/**
	 * <p>
	 * Updates the pagination buttons and labels for the Scale Today data
	 * </p>
	 */
	public void refreshPaginateForScaleToday(){
		if(ScalesTodayActivity.getInstance().hasNextPage()){
			nextBt.setEnabled(true);
			nextBt.setTextColor(Color.rgb(255, 177, 62));
			lastPagetBt.setEnabled(true);
			lastPagetBt.setTextColor(Color.rgb(255, 177, 62));
		} else {
			nextBt.setEnabled(false);
			nextBt.setTextColor(Color.rgb(49, 49, 49));
			lastPagetBt.setEnabled(false);
			lastPagetBt.setTextColor(Color.rgb(49, 49, 49));
		}
		
		if(ScalesTodayActivity.getInstance().hasPreviousPage()){
			previoustBt.setEnabled(true);
			previoustBt.setTextColor(Color.rgb(255, 177, 62));
			firstPageBt.setEnabled(true);
			firstPageBt.setTextColor(Color.rgb(255, 177, 62));
		} else {
			previoustBt.setEnabled(false);
			previoustBt.setTextColor(Color.rgb(49, 49, 49));
			firstPageBt.setEnabled(false);
			firstPageBt.setTextColor(Color.rgb(49, 49, 49));
		}
		
		int totalRecords = ScalesTodayActivity.getInstance().getTotalRecords();
		int pageSize =  ScalesTodayActivity.getInstance().getPageSize();
		int curPageIndex = ScalesTodayActivity.getInstance().getCurrentPageIndex();
		String interval = "";
		
		if(pageSize >= totalRecords){
			interval = String.valueOf(totalRecords);
		} else if (ScalesTodayActivity.getInstance().hasNextPage()){
			interval = String.valueOf((curPageIndex*pageSize)+1) + "-" + String.valueOf((curPageIndex+1)*pageSize);
		} else {
			interval = String.valueOf((curPageIndex*pageSize)+1) + "-" + String.valueOf(totalRecords);
		}
		
		if(totalRecords > 0){
			this.resultsLbl.setText(getString(R.string.label_show) + " " + interval + " " + getString(R.string.label_items) + " " + totalRecords + ".");
		} else {
			this.resultsLbl.setText(getString(R.string.no_results_page));
		}
	}
	
	/**
	 * <p>
	 * Updates the pagination buttons and labels for the Scale Modified data
	 * </p>
	 */
	public void refreshPaginateForScaleModifed(){
		if(ScalesModifiedActivity.getInstance().hasNextPage()){
			nextBt.setEnabled(true);
			nextBt.setTextColor(Color.rgb(255, 177, 62));
			lastPagetBt.setEnabled(true);
			lastPagetBt.setTextColor(Color.rgb(255, 177, 62));
		} else {
			nextBt.setEnabled(false);
			nextBt.setTextColor(Color.rgb(49, 49, 49));
			lastPagetBt.setEnabled(false);
			lastPagetBt.setTextColor(Color.rgb(49, 49, 49));
		}
		
		if(ScalesModifiedActivity.getInstance().hasPreviousPage()){
			previoustBt.setEnabled(true);
			previoustBt.setTextColor(Color.rgb(255, 177, 62));
			firstPageBt.setEnabled(true);
			firstPageBt.setTextColor(Color.rgb(255, 177, 62));
		} else {
			previoustBt.setEnabled(false);
			previoustBt.setTextColor(Color.rgb(49, 49, 49));
			firstPageBt.setEnabled(false);
			firstPageBt.setTextColor(Color.rgb(49, 49, 49));
		}
		
		int totalRecords = ScalesModifiedActivity.getInstance().getTotalRecords();
		int pageSize =  ScalesModifiedActivity.getInstance().getPageSize();
		int curPageIndex = ScalesModifiedActivity.getInstance().getCurrentPageIndex();
		String interval = "";
		
		if(pageSize >= totalRecords){
			interval = String.valueOf(totalRecords);
		} else if (ScalesModifiedActivity.getInstance().hasNextPage()){
			interval = String.valueOf((curPageIndex*pageSize)+1) + "-" + String.valueOf((curPageIndex+1)*pageSize);
		} else {
			interval = String.valueOf((curPageIndex*pageSize)+1) + "-" + String.valueOf(totalRecords);
		}
		
		if(totalRecords > 0){
			this.resultsLbl.setText(getString(R.string.label_show) + " " + interval + " " + getString(R.string.label_items) + " " + totalRecords + ".");
		} else {
			this.resultsLbl.setText(getString(R.string.no_results_page));
		}
	}
}