package com.br.mcb.pratice.fragment.filmes_rss;

import java.util.List;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.br.mcb.pratice.fragment.R;
import com.br.mcb.utils.graphics.Util;

public class FilmesRssAdapter extends BaseAdapter {

	private Context context;
	private List<Filme> filmes;
	ImageView imgImagem;

	public FilmesRssAdapter(Context context, List<Filme> filmes) {
		this.context = context;
		this.filmes = filmes;
	}

	@Override
	public int getCount() {
		return filmes.size();
	}

	@Override
	public Object getItem(int position) {
		return filmes.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup viewGroup) {
		Filme filme = filmes.get(position);

		View view = convertView;

		if (view == null) {
			LayoutInflater inflater = (LayoutInflater) context
					.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

			view = inflater.inflate(R.layout.item_lista_filmes, null);
		}

		imgImagem = (ImageView) view.findViewById(R.id.img_filmerss_imagem);
		TextView txtTitulo = (TextView) view
				.findViewById(R.id.txt_filmerss_titulo);
		TextView txtData = (TextView) view.findViewById(R.id.txt_filmerss_data);
		TextView txtLink = (TextView) view.findViewById(R.id.txt_filmerss_link);
		TextView txtCategoria = (TextView) view
				.findViewById(R.id.txt_filmerss_categoria);
		WebView webDescricao = (WebView) view
				.findViewById(R.id.web_filmerss_descricao);
		TextView webSinopseTitle = (TextView) view
				.findViewById(R.id.txt_filmerss_sinopse_title);
		WebView webSinopse = (WebView) view
				.findViewById(R.id.web_filmerss_sinopse);

		txtTitulo.setText(filme.getTitulo());
		txtData.setText(filme.getData());
		txtLink.setText(filme.getLink());
		txtCategoria.setText(filme.getCategoria());
		webDescricao.loadDataWithBaseURL("", filme.getDescricao(), "text/html",
				"utf-8", null);
		webSinopse.loadDataWithBaseURL("", filme.getSinopse(), "text/html",
				"utf-8", null);
		if ((filme.getSinopse() == null) || (filme.getSinopse().isEmpty())) {
			webSinopseTitle.setVisibility(View.GONE);
			webSinopse.setVisibility(View.GONE);
		}
		if ((filme.getImagem() != null) && (!filme.getImagem().isEmpty()))
			new BitmapAsync().execute(filme.getImagem());

		return view;
	}

	private class BitmapAsync extends AsyncTask<String, Void, Bitmap> {

		@Override
		protected void onPostExecute(Bitmap result) {
			imgImagem.setImageBitmap(result);
			super.onPostExecute(result);
		}

		@Override
		protected Bitmap doInBackground(String... params) {
			return Util.getImageBitmap(params[0]);
		}

	}
}
