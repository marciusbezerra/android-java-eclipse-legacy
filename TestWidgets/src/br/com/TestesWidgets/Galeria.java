package br.com.TestesWidgets;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.Button;
import android.widget.Gallery;
import android.widget.ImageView;
import android.widget.LinearLayout;
import br.com.TestesWidgets.util.Util;

import com.mcbsistemas.util.FileDialog;

public class Galeria extends Activity {

	private static final int FOLDER_OK = 1;
	private static final int MENU_CREDITOS = 1;
	private static final int MENU_BROWSER = 2;
	private static final String CFG_APP = "CFG_APP";
	private static final String CFG_KEY_IMGFOLDER = "CFG_KEY_IMGFOLDER";
	private GaleriaImageAdapter gia = null;
	private Gallery g = null;
	LinearLayout lbrowser = null;
	LinearLayout lgallery = null;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		try {
			setContentView(R.layout.galeria);

			g = (Gallery) findViewById(R.id.g_gallery);
			Button bt = (Button) findViewById(R.id.bt_browser);
			ImageView i = (ImageView) findViewById(R.id.img_visualizacao);
			lbrowser = (LinearLayout) findViewById(R.id.layout_bt_brower);
			lgallery = (LinearLayout) findViewById(R.id.layout_gallery);
			//gia = new GaleriaImageAdapter(Galeria.this);
			CreateGallery();
			g.setSpacing(3);

			//String startPath = Util.GetSetting(Galeria.this, CFG_APP,
			//		CFG_KEY_IMGFOLDER, Environment.DIRECTORY_PICTURES);
			//gia.setStartPath(startPath);
			//gia.SearchFiles();
			g.setAdapter(gia);

			g.setOnItemClickListener(new OnItemClickListener() {

				@Override
				public void onItemClick(AdapterView<?> arg0, View view,
						int pos, long arg3) {
					ImageView big = (ImageView) findViewById(R.id.img_visualizacao);
					ImageView small = (ImageView) view;
					big.setImageDrawable(small.getDrawable());
				}

			});

			bt.setOnClickListener(new View.OnClickListener() {

				@Override
				public void onClick(View v) {
					browseForFolders();
				}
			});

			i.setOnClickListener(new View.OnClickListener() {

				@Override
				public void onClick(View v) {
					if ((lbrowser.getVisibility() == LinearLayout.VISIBLE)
							|| (lgallery.getVisibility() == LinearLayout.VISIBLE)) {
						lbrowser.setVisibility(LinearLayout.GONE);
						lgallery.setVisibility(LinearLayout.GONE);
					} else {
						setLayout();
					}
				}
			});
			setLayout();
		} catch (Exception e) {
			Util.ShowMessage(e.getMessage(), "Erro", Galeria.this);
		}
	}

	private void setLayout() {
		if (g.getCount() == 0) {
			lbrowser.setVisibility(LinearLayout.VISIBLE);
			lgallery.setVisibility(LinearLayout.GONE);
		} else {
			lbrowser.setVisibility(LinearLayout.GONE);
			lgallery.setVisibility(LinearLayout.VISIBLE);
		}
	}

	private void browseForFolders() {
		Intent folderBrowser = new Intent(Galeria.this, FileDialog.class);
		folderBrowser.putExtra(FileDialog.START_PATH, Util.GetSetting(
				Galeria.this, CFG_APP, CFG_KEY_IMGFOLDER,
				Environment.DIRECTORY_PICTURES));
		folderBrowser.putExtra(FileDialog.CAN_SELECT_DIR, true);
		folderBrowser.putExtra(FileDialog.ONLY_DIRS, true);
		startActivityForResult(folderBrowser, FOLDER_OK);
	}

	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		try {
			if (requestCode == FOLDER_OK) {
				String startPath = data.getStringExtra(FileDialog.RESULT_PATH);
				gia.setStartPath(startPath);
				gia.SearchFiles();
				g.setAdapter(gia);
				setLayout();
				Util.SaveSetting(Galeria.this, CFG_APP, CFG_KEY_IMGFOLDER,
						startPath);
			}
		} catch (Exception e) {
			if (e.getMessage() == null)
				Util.ShowMessage(e.getClass().getName(), "Atenção",
						Galeria.this);
			else
				Util.ShowMessage(e.getMessage(), "Atenção", Galeria.this);

		}
		super.onActivityResult(requestCode, resultCode, data);
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		menu.add(0, MENU_BROWSER, 0, "Selecionar diretório");
		menu.add(0, MENU_CREDITOS, 0, "Créditos");
		return super.onCreateOptionsMenu(menu);
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		switch (item.getItemId()) {
		case MENU_BROWSER:
			browseForFolders();
			break;
		case MENU_CREDITOS:
			// TODO: Fazer os créditos
			Util.ShowMessage(
					"Por\nMarcius C. Bezerra\n[contato removido]",
					"Créditos", Galeria.this);
			break;
		default:
			break;
		}
		return super.onOptionsItemSelected(item);
	}
	
	@Override
	protected void onSaveInstanceState(Bundle outState) {
		// TODO Auto-generated method stub
		super.onSaveInstanceState(outState);
	}
	
	@Override
	public Object onRetainNonConfigurationInstance() {
		return gia;
	}
	
	private void CreateGallery() {
		gia = null;
		if (getLastNonConfigurationInstance() != null) {
			gia = (GaleriaImageAdapter)getLastNonConfigurationInstance();
		} else 	{
			gia = new GaleriaImageAdapter(Galeria.this);
			String startPath = Util.GetSetting(Galeria.this, CFG_APP,
					CFG_KEY_IMGFOLDER, Environment.DIRECTORY_PICTURES);
			gia.setStartPath(startPath);
			try {
				gia.SearchFiles();
			} catch (Exception e) {
				e.printStackTrace();
			}			
		}
	}
}
