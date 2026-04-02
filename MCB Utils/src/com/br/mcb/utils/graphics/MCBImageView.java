package com.br.mcb.utils.graphics;

import com.br.mcb.utils.Consts;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;

@SuppressLint("ViewConstructor")
public class MCBImageView extends ImageView {

	public MCBImageView(Context context, AttributeSet attrs) {
		super(context, attrs);
		// Apenas para que possa ser usada em designtime e no findViewById
	}

	private String bitmapUrl;
	
	public MCBImageView(Context context, String bitmapUrl) {
		super(context);
		this.bitmapUrl = bitmapUrl;
	}

	public String getBitmapUrl() {
		return bitmapUrl;
	}

	public void setBitmapUrl(String bitmapUrl) {
		this.bitmapUrl = bitmapUrl;
	}

	public void loadBitmap() {
		new LoadBitmapAsync(this).execute(bitmapUrl);
	}

	private class LoadBitmapAsync extends AsyncTask<String, Void, Bitmap> {

		private MCBImageView imageView;

		public LoadBitmapAsync(MCBImageView imageView) {
			this.imageView = imageView;
		}

		@Override
		protected Bitmap doInBackground(String... params) {
			Bitmap bitmap = null;
			try {
				bitmap = Util.getImageBitmap(params[0]);
			} catch (Exception e) {
				Log.e(Consts.TagMCBImageView, "ERRO Bitmap doInBackground: "
						+ params[0], e);
			}
			return bitmap;
		}

		@Override
		protected void onPostExecute(Bitmap result) {
			try {
				imageView.setImageBitmap(result);
			} catch (Exception e) {
				Log.e(Consts.TagMCBImageView, "ERRO setImageBitmap", e);
			}
		}

	}
	
}

