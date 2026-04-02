package com.br.mcb.pratice.fragment.filmes_rss;

import java.util.ArrayList;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.ListFragment;
import android.view.View;
import android.widget.ListView;

public class FilmesRssFragment extends ListFragment {

	@Override
	public void onCreate(Bundle savedInstanceState) {
		
		ArrayList<SiteFilmes> siteFilmes = new ArrayList<SiteFilmes>();
		
		siteFilmes.add(new SiteFilmes("e-PIPOCA", "http://www.epipoca.com.br/rss/filmes.php"));
		siteFilmes.add(new SiteFilmes("Sapo Cinema Estréias", "http://services.sapo.pt/RSS/Feed/sapo/cinema/estreias"));
		siteFilmes.add(new SiteFilmes("Sapo Vídeos", "http://videos.sapo.pt/sapocinema/rss"));
		siteFilmes.add(new SiteFilmes("Cinema e Muito Mais", "http://www.cinemaemuitomais.com/rss/all.xml"));
		
		setListAdapter(new SiteFilmesAdapter(getActivity(), siteFilmes));
		
		super.onCreate(savedInstanceState);
	}
	
	@Override
	public void onListItemClick(ListView l, View v, int position, long id) {
		super.onListItemClick(l, v, position, id);
		Intent i = new Intent(getActivity(), FilmesRssActivity.class);
		SiteFilmes siteFilmes = (SiteFilmes)l.getItemAtPosition(position);
		i.putExtra("titulo", siteFilmes.getTitulo());
		i.putExtra("urlRss", siteFilmes.getUrlRss());
		startActivity(i);
	}

}
