package com.br.mcb.videosearch;
import android.app.Activity;
import android.app.SearchManager;
import android.content.Intent;
import android.os.Bundle;


public class SearchActivity extends Activity {
	@Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        Intent search = getIntent();
        
        if (Intent.ACTION_SEARCH.equals(search.getAction())) {
        	Intent main = new Intent(this, MainActivity.class);
        	main.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        	main.putExtra(SearchManager.QUERY, search.getStringExtra(SearchManager.QUERY));
        	startActivity(main);
        	finish();
        }
    }
}
