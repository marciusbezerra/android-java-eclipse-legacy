package com.br.mcb.pratice.fragment.webservice.xml;

import java.util.Hashtable;
import java.util.List;

import com.br.mcb.utils.graphics.MCBImageView;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;

public class FlickrGridViewAdapter extends ArrayAdapter<FlickrImagem> {
	
	private Hashtable<Integer, ImageView> ListaImageViews; 

	public FlickrGridViewAdapter(Context context, int textViewResourceId,
			List<FlickrImagem> objects) {
		super(context, textViewResourceId, objects);
		ListaImageViews = new Hashtable<Integer, ImageView>();
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		MCBImageView imageView = (MCBImageView) ListaImageViews.get(position);
		if (imageView == null) {
			imageView = new MCBImageView(getContext(), getItem(position)
					.getUrlThumbnail());
			imageView.setLayoutParams(new AbsListView.LayoutParams(
					getPixels(70), getPixels(70)));
			imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
			imageView.loadBitmap();
			
			ListaImageViews.put(position, imageView);
		};

		return imageView;
	}

	public int getPixels(int dp) {
		final float scale = getContext().getResources().getDisplayMetrics().density;
		int px = (int) (dp * scale + 0.5f);
		return px;
	}
	
}
