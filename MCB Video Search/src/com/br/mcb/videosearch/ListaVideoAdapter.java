package com.br.mcb.videosearch;

import java.util.List;

import android.content.Context;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.br.mcb.utils.graphics.MCBImageView;

public class ListaVideoAdapter extends ArrayAdapter<Video> {

	public ListaVideoAdapter(Context context, int textViewResourceId,
			List<Video> objects) {
		super(context, textViewResourceId, objects);
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {

		View view = null;

		if (convertView == null) {
			LayoutInflater inflater = (LayoutInflater) getContext()
					.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
			view = inflater.inflate(R.layout.item_list_searchvideo, null);
			
			Video video = getItem(position);
			
			MCBImageView imageView = (MCBImageView)view.findViewById(R.id.item_list_img_video);
			TextView txtTitulo = (TextView)view.findViewById(R.id.item_list_titulo);
			TextView txtData = (TextView)view.findViewById(R.id.item_list_data);
			TextView txtDescricao = (TextView)view.findViewById(R.id.item_list_descricao);
			
			imageView.setBitmapUrl(video.getThumbnail());
			imageView.loadBitmap();
			txtTitulo.setText(video.getTitle());
			txtData.setText(video.getPubDate());
			txtDescricao.setText(video.getDescription());
			
		} else {
			view = convertView;
		}

		return view;
	}

}
