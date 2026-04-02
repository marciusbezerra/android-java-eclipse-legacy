package com.br.mcb.pratice.fragment.filmes_rss;

import java.util.List;

import com.br.mcb.pratice.fragment.R;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class SiteFilmesAdapter extends BaseAdapter {

	private Context context;
	private List<SiteFilmes> listaSites;

	public SiteFilmesAdapter(Context context, List<SiteFilmes> listaSites) {
		this.context = context;
		this.listaSites = listaSites;
	}

	@Override
	public int getCount() {
		return listaSites.size();
	}

	@Override
	public Object getItem(int position) {
		return listaSites.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		SiteFilmes siteFilmes = listaSites.get(position);
		LayoutInflater inflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		View view = inflater.inflate(R.layout.item_lista_site_filmes, null);
		TextView txtSite = (TextView)view.findViewById(R.id.textViewSiteFilmes);
		TextView txtRss = (TextView)view.findViewById(R.id.textViewUrlRss);
		txtSite.setText(siteFilmes.getTitulo());
		txtRss.setText(siteFilmes.getUrlRss());
		return view;
	}

}
