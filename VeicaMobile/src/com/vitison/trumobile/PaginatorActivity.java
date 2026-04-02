package com.vitison.trumobile;

import java.util.HashMap;
import java.util.Vector;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;

import com.vitison.util.Paginator;
import com.vitson.constants.ScaleConstants;

/**
 * <p>
 *  Activity binded with a data paginator
 * </p> 
 */
public abstract class PaginatorActivity extends Activity {
	
	
	/** paginator object instance */
	protected Paginator paginator;
	
	/** application shared preferences instance */
	public SharedPreferences prefs;
	
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		this.prefs = getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, MODE_PRIVATE);
	}
	
	/**
	 * <p>
	 * Loads a page in the table
	 * </p>
	 * 
	 * @param data - Table page's data
	 */
	protected abstract void loadPage(Vector<HashMap<String, Object>> data);
	
	
	/**
	 * <p>
	 * Loads the first paginator data's page 
	 * </p>
	 */
	public void loadFirstPage(){
		this.loadPage(this.paginator.getFirstPage());
	}
	
	/**
	 * <p>
	 * Loads the last paginator data's page 
	 * </p>
	 */
	public void loadLastPage(){
		this.loadPage(this.paginator.getLastPage());
	}
	
	/**
	 * <p>
	 * Gets the next paginator data's page 
	 * </p>
	 */
	public void getNextPage(){
		this.loadPage(this.paginator.getNextPage());
	}
	
	/**
	 * <p>
	 * Gets the previous paginator data's page 
	 * </p>
	 */
	public void getPreviousPage(){
		this.loadPage(this.paginator.getPreviousPage());
	}
	
	/**
	 * <p>
	 *  Checks is there are next pages on the paginator data
	 * </p>
	 * 
	 * @return - Boolean indicating is there is next pages on the paginator
	 */
	protected boolean hasNextPage(){
		boolean hasNextPage = false;
		if(this.paginator != null){
			hasNextPage = this.paginator.hasNextPage();
		}
		
		return hasNextPage;
	}
	
	/**
	 * <p>
	 *  Checks is there are previous pages on the paginator data
	 * </p>
	 * 
	 * @return - Boolean indicating is there is previous pages on the paginator
	 */
	protected boolean hasPreviousPage(){
		boolean hasPreviousPage = false;
		if(this.paginator != null){
			hasPreviousPage = this.paginator.hasPreviousPage();
		}
		
		return hasPreviousPage;
	}
	
	/**
	 * <p>
	 * Returns the paginator's total records
	 * </p>
	 * 
	 * @return - Paginator's total records
	 */
	protected int getTotalRecords(){
		int total = 0;
		
		if(this.paginator != null){
			total =this.paginator.getTotalRecords();
		}
		
		return total;
	}
	
	/**
	 * <p>
	 * Returns the paginator's page size records
	 * </p>
	 * 
	 * @return - Paginator's page size
	 */
	protected int getPageSize(){
		int pageSize = 0;
		
		if(this.paginator != null){
			pageSize = this.paginator.getPageSize();
		}
		
		return pageSize;
	}
	
	/**
	 * <p>
	 * Returns the paginator's current page index
	 * </p>
	 * 
	 * @return - Paginator's current page index
	 */
	protected int getCurrentPageIndex(){
		int curPageIndex = 0;
		
		if(this.paginator != null){
			curPageIndex = this.paginator.getCurrentPageIndex();
		}
		
		return curPageIndex;
	}
}