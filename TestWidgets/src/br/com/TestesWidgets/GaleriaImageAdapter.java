package br.com.TestesWidgets;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

public class GaleriaImageAdapter extends BaseAdapter {

	private Context myContext;

	private List<String> listImages = new ArrayList<String>();
	
	private String startPath;

	public String getStartPath() {
		return startPath;
	}

	public void setStartPath(String startPath) {
		this.startPath = startPath;
	}

	public GaleriaImageAdapter(Context c) {
		this.myContext = c;
	}
	
	public void SearchFiles() throws Exception {
		listImages.clear();
		File file = new File(startPath);
		try {
			listfiles(file);
		} catch (Exception e) {
			throw e;
		}
	}

	@Override
	public int getCount() {
		return this.listImages.size();
	}

	@Override
	public Object getItem(int position) {
		return position;
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	@Override
	public View getView(int position, View contentView, ViewGroup parent) {
		if (this.myContext == null)
			return null;
		ImageView i = new ImageView(this.myContext);
		i.setImageURI(Uri.fromFile(new File(this.listImages.get(position))));
		i.setAdjustViewBounds(true);
		return i;
	}

	private void listfiles(File file) {
		File list[] = file.listFiles();
		Log.i("DIR", "PATH" + file.getPath());
		if (list != null) {
			for (int i = 0; i < list.length; i++) {
				File temp_file = new File(file.getAbsolutePath(),
						list[i].getName());
				Log.i("DIR", "PATH" + temp_file.getAbsolutePath());
				if (temp_file.isDirectory() && temp_file.listFiles() != null) {
					Log.i("inside", "Listando diretório");
					listfiles(temp_file);

				} else {
					String fileName = list[i].getAbsolutePath().toLowerCase();
					if (fileName.endsWith(".jpg")) {
						listImages.add(fileName);
						Log.i("File Add", i + list[i].getName());
					}
					if (fileName.endsWith(".png")) {
						listImages.add(fileName);
						Log.i("File Add", i + list[i].getName());
					}
				}
			}
		}
	}
}
