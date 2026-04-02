package com.br.mcb.pratice.fragment.webservice.xml;

import java.io.ByteArrayInputStream;
import java.util.List;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.GridView;
import android.widget.SearchView;
import android.widget.SearchView.OnQueryTextListener;
import android.widget.Toast;

import com.br.mcb.pratice.fragment.R;

public class FlickrXmlFragment extends Fragment {

	private GridView gridView;
	private FlickrGridViewAdapter adapter;

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {

		ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(
				getActivity(), R.style.ThemeDark);

		LayoutInflater darkInflater = inflater
				.cloneInContext(contextThemeWrapper);

		View view = darkInflater.inflate(R.layout.fragment_flickr_xml,
				container, false);

		contextThemeWrapper.setTheme(android.R.style.Theme_Black);

		final SearchView searchView = (SearchView) view
				.findViewById(R.id.flickr_search);
		searchView.setImeOptions(EditorInfo.IME_ACTION_SEARCH);

		gridView = (GridView) view.findViewById(R.id.flickr_gridView);

		gridView.setOnItemClickListener(new OnItemClickListener() {

			@Override
			public void onItemClick(AdapterView<?> a, View v, int position,
					long l) {
				FlickrImagem imagem = (FlickrImagem) gridView
						.getItemAtPosition(position);
				Intent i = new Intent(getActivity(), FlickrImagemActivity.class);
				i.putExtra("url", imagem.getUrlMedium());
				startActivity(i);
			}
		});

		OnQueryTextListener queryTextListener = new OnQueryTextListener() {

			@Override
			public boolean onQueryTextSubmit(String query) {
				new FlickrPhotoSearchAsync().execute(query);
				searchView.setIconified(true);
				return true;
			}

			@Override
			public boolean onQueryTextChange(String newText) {
				return true;
			}
		};

		searchView.setOnQueryTextListener(queryTextListener);

		return view;
	}

	class FlickrPhotoSearchAsync extends
			AsyncTask<String, Void, List<FlickrImagem>> {

		ProgressDialog dialog;
		Exception error;

		@Override
		protected void onPreExecute() {
			error = null;
			dialog = ProgressDialog.show(getActivity(), "Aguarde",
					"Aguarde, pesquisando...");
		}

		@Override
		protected List<FlickrImagem> doInBackground(String... params) {

			List<FlickrImagem> imagems = null;
			FlickrWebService service = new FlickrWebService(
					"698da995b4d1ee163615139fdc182c1f");

			try {
				String xml = service.FlickrPhotoSearch(params[0]);
				imagems = service
						.ReadFlickrImagensXml(new ByteArrayInputStream(xml
								.getBytes()));
			} catch (Exception e) {
				dialog.dismiss();
				error = e;
				e.printStackTrace();
			}
			return imagems;
		}

		@Override
		protected void onPostExecute(List<FlickrImagem> result) {
			if (error == null) {
				if ((result == null) || (result.size() == 0))
					gridView.setAdapter(null);
				else {
					adapter = new FlickrGridViewAdapter(getActivity(), 0,
							result);
					gridView.setAdapter(adapter);
					adapter.notifyDataSetChanged();
				}
			} else {
				Toast.makeText(getActivity(), error.getMessage(),
						Toast.LENGTH_LONG).show();
			}
			dialog.dismiss();
		}
	}
}
