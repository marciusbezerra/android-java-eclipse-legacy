package br.com.mcbfactory;

import java.io.File;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class FotoeVideodoSDActivity extends Activity implements OnClickListener {
    @Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);
	}

	/** Called when the activity is first created. */
	
    Button BtnToFoto;
    Button BtnToVideo;
	
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        
        Button BtnToFoto = (Button)findViewById(R.id.BtnToFoto);
        Button BtnToVideo = (Button)findViewById(R.id.BtnToVideo);
        
        BtnToFoto.setOnClickListener(this);
        BtnToVideo.setOnClickListener(this);
    }

	@Override
	public void onClick(View v) {
		if (v.getId() == R.id.BtnToFoto) {
			Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
			startActivity(intent);
			String caminho = Environment.getExternalStorageDirectory() + "/" + 
					System.currentTimeMillis() + ".jpg";
			File file = new File(caminho);
			Uri fileUri = Uri.fromFile(file);
			intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri);
			
			AlertDialog.Builder alert = new AlertDialog.Builder(this);
			alert.setMessage("Imagem salva em: " + fileUri);
			alert.show();
		}
		if (v.getId() == R.id.BtnToVideo) {
			Intent intent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
			startActivity(intent);
			String caminho = Environment.getExternalStorageDirectory() + "/" + 
					System.currentTimeMillis() + ".mp4";
			File file = new File(caminho);
			Uri fileUri = Uri.fromFile(file);
			intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri);
			
			AlertDialog.Builder alert = new AlertDialog.Builder(this);
			alert.setMessage("Vídeo salvo em: " + fileUri);
			alert.show();
		}
	}
}