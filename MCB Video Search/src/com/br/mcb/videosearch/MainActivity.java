package com.br.mcb.videosearch;

import java.util.List;

import com.br.mcb.videosearch.sapo.Video;

import android.app.Activity;
import android.app.SearchManager;
import android.app.SearchableInfo;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ListView;
import android.widget.SearchView;

public class MainActivity extends Activity {

	private ListView listView;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);

		Intent i = getIntent();
		String searchText = i.getStringExtra(SearchManager.QUERY);

		listView = (ListView) findViewById(R.id.list_videos);

		new GetVideoAsync().execute("gostosa");

		if (searchText != null) {

		}
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		getMenuInflater().inflate(R.menu.activity_main, menu);

		// TODO: Por ícones melhores no ActionBar

		SearchManager searchManager = (SearchManager) getSystemService(Context.SEARCH_SERVICE);
		SearchView searchView = (SearchView) menu.findItem(R.id.menu_seach)
				.getActionView();
		SearchableInfo info = searchManager
				.getSearchableInfo(getComponentName());
		searchView.setSearchableInfo(info);
		searchView.setIconifiedByDefault(false);
		return true;
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		switch (item.getItemId()) {
		case android.R.id.home:
			Intent i = new Intent(this, MainActivity.class);
			// TODO: Testar sem essa flag
			i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
			startActivity(i);
			return true;
		default:
			return super.onOptionsItemSelected(item);
		}
	}

	public class GetVideoAsync extends AsyncTask<String, Void, List<Video>> {

		private Exception error;

		@Override
		protected void onPreExecute() {
			error = null;
			super.onPreExecute();
		}

		@Override
		protected List<Video> doInBackground(String... params) {

			List<Video> videos = null;
			try {
				VSWebService vsWebService = new VSWebService();
				videos = vsWebService.GetVideos(params[0]);
			} catch (Exception e) {
				error = e;
				e.printStackTrace();
			}
			return videos;
		}

		@Override
		protected void onPostExecute(List<Video> videos) {
//			ListaVideoAdapter adapter = new ListaVideoAdapter(
//					MainActivity.this, 0, videos);
//			listView.setAdapter(adapter);
//			adapter.notifyDataSetChanged();
		}

	}

}
