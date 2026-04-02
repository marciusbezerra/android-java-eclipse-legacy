package com.br.mcb.pratice.fragment.filmes_rss;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import android.app.ListActivity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Toast;

public class FilmesRssActivity extends ListActivity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		Intent i = getIntent();

		SiteFilmes siteFilmes = new SiteFilmes(i.getStringExtra("titulo"),
				i.getStringExtra("urlRss"));

		if (!siteFilmes.getTitulo().isEmpty())
			getWindow().setTitle(siteFilmes.getTitulo());

		if (siteFilmes.getUrlRss().isEmpty()) {
			Toast.makeText(this, siteFilmes.getTitulo() + " - Está sem Url!",
					Toast.LENGTH_LONG).show();
		} else {
			new RssAsyncTask().execute(siteFilmes.getUrlRss());
		}
	}

	private List<Filme> readXml(InputStream is) {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory
					.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document xmlDocument = builder.parse(is);

			NodeList posts = xmlDocument.getElementsByTagName("item");

			if (posts.getLength() > 0) {

				List<Filme> filmes = new ArrayList<Filme>();

				for (int i = 0; i < posts.getLength() && i < 10; i++) {
					Node post = posts.item(i);

					NodeList postInfo = post.getChildNodes();

					if (postInfo.getLength() > 0) {
						Filme filme = new Filme();

						for (int j = 0; j < postInfo.getLength(); j++) {
							Node info = postInfo.item(j);

							if (info.getNodeName().equals("title"))
								filme.setTitulo(info.getTextContent());
							if (info.getNodeName().equals("link"))
								filme.setLink(info.getTextContent());
							if (info.getNodeName().equals("description"))
								filme.setDescricao(info.getTextContent());
							if (info.getNodeName().equals("pubDate"))
								filme.setData(info.getTextContent());
							if (info.getNodeName().equals("sapo:synopse"))
								filme.setSinopse(info.getTextContent());
							if (info.getNodeName().equals("category"))
								filme.setCategoria(info.getTextContent());
							if (info.getNodeName().equals("media:content")) {
								if (info.getAttributes().getNamedItem("type").getTextContent().equals("image/jpeg"))
									filme.setImagem(info.getAttributes().getNamedItem("url").getTextContent());
							}
						}
						filmes.add(filme);
					}
				}

				return filmes;
			}
		} catch (Throwable ex) {
			Toast.makeText(this, ex.getMessage(), Toast.LENGTH_LONG).show();
		}
		return null;
	}

	class RssAsyncTask extends AsyncTask<String, Void, List<Filme>> {

		ProgressDialog dialog;

		@Override
		protected void onPreExecute() {
			super.onPreExecute();
			dialog = ProgressDialog.show(FilmesRssActivity.this, "Aguarde",
					"Baixando conteúdo RSS...");
		}

		@Override
		protected List<Filme> doInBackground(String... params) {
			List<Filme> filmes = null;
			HttpURLConnection connection = null;
			InputStream is = null;

			try {
				URL url = new URL(params[0]);
				connection = (HttpURLConnection) url.openConnection();
				connection.connect();
				is = connection.getInputStream();
				filmes = readXml(is);

			} catch (Throwable ex) {
				Toast.makeText(FilmesRssActivity.this, ex.getMessage(),
						Toast.LENGTH_LONG).show();
			} finally {
				try {
					if (is != null)
						is.close();
					if (connection != null)
						connection.disconnect();
				} catch (Throwable t) {
				}
			}
			return filmes;
		}

		@Override
		protected void onPostExecute(List<Filme> result) {
			super.onPostExecute(result);
			dialog.dismiss();
			FilmesRssActivity.this.setListAdapter(new FilmesRssAdapter(
					FilmesRssActivity.this, result));
		}

	}

}
