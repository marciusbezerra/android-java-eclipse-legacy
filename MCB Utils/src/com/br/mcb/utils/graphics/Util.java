package com.br.mcb.utils.graphics;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;

public class Util {
	
	public static Bitmap getImageBitmap(String url) {
		Bitmap bmp = null;
		try {
			URL aUrl = new URL(url);
			URLConnection con = aUrl.openConnection();
			con.connect();
			InputStream is = con.getInputStream();
			BufferedInputStream bis = new BufferedInputStream(is);
			bmp = BitmapFactory.decodeStream(bis);
			bis.close();
			is.close();
		} catch (Exception e) {
			Log.e("IMG", "Erro lendo bitmap", e);
		}
		return bmp;
	}
	
}
