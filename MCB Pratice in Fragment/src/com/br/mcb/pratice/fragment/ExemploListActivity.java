package com.br.mcb.pratice.fragment;

import com.br.mcb.pratice.fragment.bluetooth.BluetoothFragment;
import com.br.mcb.pratice.fragment.exemplos.Exemplos;
import com.br.mcb.pratice.fragment.filmes_rss.FilmesRssFragment;
import com.br.mcb.pratice.fragment.webservice.xml.FlickrXmlFragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.NavUtils;
import android.view.MenuItem;

public class ExemploListActivity extends FragmentActivity implements
		ExemploListFragment.Callbacks {

	private boolean mTwoPane;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_exemplo_list);
		getActionBar().setDisplayHomeAsUpEnabled(true);

		if (findViewById(R.id.exemplo_detail_container) != null) {
			mTwoPane = true;
			((ExemploListFragment) getSupportFragmentManager()
					.findFragmentById(R.id.exemplo_list))
					.setActivateOnItemClick(true);
		}
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		switch (item.getItemId()) {
		case android.R.id.home:
			NavUtils.navigateUpFromSameTask(this);
			return true;
		}
		return super.onOptionsItemSelected(item);
	}

	@Override
	public void onItemSelected(String id) {
		if (id == Exemplos.BLUETOOTH) {
			if (mTwoPane) {
				BluetoothFragment fragment = new BluetoothFragment();
				getSupportFragmentManager().beginTransaction()
						.replace(R.id.exemplo_detail_container, fragment)
						.commit();
			} else {
				Intent detailIntent = new Intent(this,
						ExemploDetailActivity.class);
				detailIntent.putExtra(Exemplos.EXEMPLO_ID, Exemplos.BLUETOOTH);
				startActivity(detailIntent);
			}
		} else if (id == Exemplos.FILMES_RSS) {
			if (mTwoPane) {
				FilmesRssFragment fragment = new FilmesRssFragment();
				getSupportFragmentManager().beginTransaction()
						.replace(R.id.exemplo_detail_container, fragment)
						.commit();
			} else {
				Intent detailIntent = new Intent(this,
						ExemploDetailActivity.class);
				detailIntent.putExtra(Exemplos.EXEMPLO_ID, Exemplos.FILMES_RSS);
				startActivity(detailIntent);
			}
		} else if (id == Exemplos.FLICKR_XML) {
			if (mTwoPane) {
				FlickrXmlFragment fragment = new FlickrXmlFragment();
				getSupportFragmentManager().beginTransaction()
					.replace(R.id.exemplo_detail_container, fragment)
					.commit();
			} else {
				Intent detailIntent = new Intent(this, ExemploDetailActivity.class);
				detailIntent.putExtra(Exemplos.EXEMPLO_ID, Exemplos.FLICKR_XML);
				startActivity(detailIntent);
			}
		} else if (id == Exemplos.MAKE_EXCEL) {
			if (mTwoPane) {
				JExcelFragment fragment = new JExcelFragment();
				getSupportFragmentManager().beginTransaction()
					.replace(R.id.exemplo_detail_container, fragment)
					.commit();
			} else {
				Intent detailIntent = new Intent(this, ExemploDetailActivity.class);
				detailIntent.putExtra(Exemplos.EXEMPLO_ID, Exemplos.MAKE_EXCEL);
				startActivity(detailIntent);
			}			
		} else {
			if (mTwoPane) {
				HomeFragment fragment = new HomeFragment();
				getSupportFragmentManager().beginTransaction()
						.replace(R.id.exemplo_detail_container, fragment)
						.commit();

			} else {
				Intent detailIntent = new Intent(this,
						ExemploDetailActivity.class);
				detailIntent.putExtra(Exemplos.EXEMPLO_ID, Exemplos.HOME);
				startActivity(detailIntent);
			}
		}
	}
}
