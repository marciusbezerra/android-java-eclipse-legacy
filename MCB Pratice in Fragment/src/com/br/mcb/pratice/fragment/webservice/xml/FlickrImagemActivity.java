package com.br.mcb.pratice.fragment.webservice.xml;

import android.app.Activity;
import android.os.Bundle;

import com.br.mcb.pratice.fragment.R;
import com.br.mcb.utils.graphics.MCBImageView;

public class FlickrImagemActivity extends Activity {
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_img_flickr_xml);
		MCBImageView imageView = (MCBImageView) findViewById(R.id.flickr_img);
		String url = getIntent().getStringExtra("url");
		imageView.setBitmapUrl(url);
		imageView.loadBitmap();
	}
	
}
