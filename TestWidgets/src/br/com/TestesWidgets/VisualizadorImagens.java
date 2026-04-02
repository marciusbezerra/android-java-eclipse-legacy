package br.com.TestesWidgets;

import br.com.TestesWidgets.R.id;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class VisualizadorImagens extends Activity {
	
	ImageView Imagem;
	TextView Info;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.visualizador_imagens);
		
		Button btImg1 = (Button) findViewById(id.vt_bt_img1);
		Button btImg2 = (Button) findViewById(id.vt_bt_img2);
		Imagem = (ImageView) findViewById(id.vi_imagem);
		Info = (TextView) findViewById(id.vi_info);
		
		btImg1.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View v) {
				Imagem.setImageResource(R.drawable.img1);
				Info.setText("Foto 1");
			}
		});

		btImg2.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View v) {
				Imagem.setImageResource(R.drawable.img2);
				Info.setText("Foto 2");
			}
		});
	}

}
