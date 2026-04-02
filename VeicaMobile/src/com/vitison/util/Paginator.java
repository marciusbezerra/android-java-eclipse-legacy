package com.vitison.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

import android.util.Log;

/**
 * <p>
 * Class responsible to paginate the data for the web service response
 * </p>
 */
public class Paginator {
	
	private int pageSize = 30;
	private Vector<Vector<HashMap<String, Object>>> pages;
	private int currentIndex = -1;
	
	/**
	 * <p>
	 *  Creates the pages from the data received
	 * </p>
	 * 
	 * @param data - Data received
	 */
	public Paginator (Vector<HashMap<String, Object>> data){
		this.setup(data);
	}
	
	/**
	 * <p>
	 *  Creates the pages from the data received setting a specified page size
	 * </p>
	 * 
	 * @param data - Data received
	 */
	public Paginator (Vector<HashMap<String, Object>> data, int pageSize){
		this.pageSize = pageSize;
		this.setup(data);
	}
	
	/**
	 * <p>
	 * Setups the pages data
	 * </p>
	 * 
	 * @param data - Data to be paginated
	 */
	private void setup(Vector<HashMap<String, Object>> data){
        this.pages = new Vector<Vector<HashMap<String, Object>>>();
		
        if(data != null){
		   for(Iterator<HashMap<String, Object>> it = data.iterator(); it.hasNext();){
			   Vector<HashMap<String, Object>> p = new Vector<HashMap<String, Object>>();
			   for(int i=0;i<pageSize;i++){
				   if(it.hasNext()){
				      p.add(it.next());
				   } else {
				   	  break;
				   }
			   }
			   pages.add(p);
		   }
        }
	}
	
	/**
	 * <p>
	 *  Returns the the next data page or null if there is no next more pages
	 * </p>
	 * 
	 * @return
	 */
	public Vector<HashMap<String, Object>> getNextPage(){
		Vector<HashMap<String, Object>> p = null;
		
		if(currentIndex < this.pages.size()-1){
			++this.currentIndex;
		}
		
		/* checks if there's any data page */
		if(this.pages.size() > 0){
			p = this.pages.elementAt(currentIndex);
		} else {
			p = new Vector<HashMap<String,Object>>();
		}
		
		Log.d("TrueMobile", "next page index: " + currentIndex + " pageSize is: " +  this.pages.size());
		
		return p;
	}
	
	/**
	 * <p>
	 *  Returns the the next data page or null if there is no previous more pages
	 * </p>
	 * 
	 * @return
	 */
	public Vector<HashMap<String, Object>> getPreviousPage(){
		Vector<HashMap<String, Object>> p = null;
		
		if(currentIndex > 0){
			--this.currentIndex;
		}
		
		/* checks if there's any data page */
		if(this.pages.size() > 0){
			p = this.pages.elementAt(currentIndex);
		} else {
			p = new Vector<HashMap<String,Object>>();
		}
		
		Log.d("TrueMobile", "previous page index: " + currentIndex + " pageSize is: " +  this.pages.size());
		
		return p;
	}
	
	/**
	 * <p>
	 * Get the first data page and set the page index at the begining
	 * </p>
	 * 
	 * @return - First page data
	 */
	public Vector<HashMap<String, Object>> getFirstPage(){
		this.currentIndex = -1;
		return this.getNextPage();
	}
	
	/**
	 * <p>
	 * Get the last data page and set the page index at the end
	 * </p>
	 * 
	 * @return - Last page data
	 */
	public Vector<HashMap<String, Object>> getLastPage(){
		this.currentIndex = this.pages.size()-2;
		return this.getNextPage();
	}
	
	/**
	 * <p>
	 * Get the number of registers of each page
	 * </p>
	 * 
	 * @return - Page size
	 */
	public int getPageSize(){
		return this.pageSize;
	}
	
	/**
	 * <p>
	 *  Return boolean indicating is there is still a next page
	 * </p>
	 * 
	 * @return - Boolean indicating whether there are next pages to iterate 
	 */
	public boolean hasNextPage(){
		boolean hasNextPage;
		if(currentIndex < this.pages.size()-1 && this.pages.size() > 1){
			hasNextPage = true;
		} else {
			hasNextPage = false;
		}
		
		return hasNextPage;
	}
	
	/**
	 * <p>
	 *  Return boolean indicating is there is a previous page
	 * </p>
	 * 
	 * @return - Boolean indicating whether there are previous pages to iterate 
	 */
	public boolean hasPreviousPage(){
		boolean hasPreviousPage;
		if(currentIndex > 0  && this.pages.size() > 1){
			hasPreviousPage = true;
		} else {
			hasPreviousPage = false;
		}
		
		return hasPreviousPage;
	}
	
	/**
	 * <p>
	 * Returns the current page index
	 * </p>
	 * 
	 * @return - Current page index
	 */
	public int getCurrentPageIndex(){
		return this.currentIndex;
	}
	
	
	/**
	 * <p>
	 * Returns the total number of records
	 * </p>
	 * 
	 * @return - Total number of records
	 */
	public int getTotalRecords(){
		int total = 0;
		
		if(this.pages.size() == 1){
			total = this.pages.elementAt(0).size();
		} else if(this.pages.size() > 1){
			total = (this.pageSize * (this.pages.size()-1)) + this.pages.elementAt((this.pages.size()-1)).size();
		}
		
		return total;
	}
}