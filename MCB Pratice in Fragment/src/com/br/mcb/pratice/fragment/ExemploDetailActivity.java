package com.br.mcb.pratice.fragment;

import com.br.mcb.pratice.fragment.bluetooth.BluetoothFragment;
import com.br.mcb.pratice.fragment.exemplos.Exemplos;
import com.br.mcb.pratice.fragment.filmes_rss.FilmesRssFragment;
import com.br.mcb.pratice.fragment.webservice.xml.FlickrXmlFragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.NavUtils;
import android.view.MenuItem;
import android.widget.Toast;

public class ExemploDetailActivity extends FragmentActivity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_exemplo_detail);

		getActionBar().setDisplayHomeAsUpEnabled(true);

		if (savedInstanceState == null) {
			Fragment fragment = null;
			String Exemplo_Id = getIntent().getStringExtra(Exemplos.EXEMPLO_ID);

			if (Exemplo_Id != null) {
				if (Exemplo_Id.equals(Exemplos.BLUETOOTH))
					fragment = new BluetoothFragment();
				else if (Exemplo_Id.equals(Exemplos.FILMES_RSS))
					fragment = new FilmesRssFragment();
				else if (Exemplo_Id.equals(Exemplos.HOME))
					fragment = new HomeFragment();
				else if (Exemplo_Id.equals(Exemplos.FLICKR_XML))
					fragment = new FlickrXmlFragment();
				else if (Exemplo_Id.equals(Exemplos.MAKE_EXCEL))
					fragment = new JExcelFragment();
			}

			if (fragment == null)
				Toast.makeText(getBaseContext(),
						Exemplo_Id + " não implementado!", Toast.LENGTH_SHORT)
						.show();
			else
				getSupportFragmentManager().beginTransaction()
						.add(R.id.exemplo_detail_container, fragment)
						.commit();
		}
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		if (item.getItemId() == android.R.id.home) {
			NavUtils.navigateUpTo(this, new Intent(this,
					ExemploListActivity.class));
			return true;
		}

		return super.onOptionsItemSelected(item);
	}
}
