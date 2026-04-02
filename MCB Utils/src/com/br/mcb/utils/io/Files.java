package com.br.mcb.utils.io;

import java.io.File;
import java.util.List;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.webkit.MimeTypeMap;

public class Files {

	public static String getExtension(String filename) {
		int index = filename.lastIndexOf(".");
		if (index == -1)
			return "";
		else {
			return filename.substring(index + 1, filename.length());
		}
	}

	public static String getMimeType(String filename) {
		String extension = MimeTypeMap.getFileExtensionFromUrl(filename);
		String webKitMimeType = null;

		if (extension.length() > 0) {
			webKitMimeType = MimeTypeMap.getSingleton()
					.getMimeTypeFromExtension(extension);
		}

		return (webKitMimeType != null) ? webKitMimeType : "*/*";
	}

	public static Intent getFileDefaultViewIntent(Uri uri, Context context) {
		PackageManager manager = context.getPackageManager();
		Intent intent = new Intent(Intent.ACTION_VIEW);
		String filename = (new File(uri.getPath())).getName();
		intent.setDataAndType(uri, getMimeType(filename));
		final List<ResolveInfo> lri = manager.queryIntentActivities(intent,
				PackageManager.MATCH_DEFAULT_ONLY);

		if (lri.size() > 0)
			return intent;

		return null;
	}

}
