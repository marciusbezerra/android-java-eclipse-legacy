package br.com.mcb.mcbserviceapplication;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import android.annotation.TargetApi;
import android.app.Notification;
import android.os.Build;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.widget.Toast;
import br.com.mcb.mcbserviceapplication.db.InfoReceivedRepo;
import br.com.mcb.mcbserviceapplication.model.InfoReceived;
import br.com.mcb.mcbserviceapplication.utils.MCBUtils;

@TargetApi(Build.VERSION_CODES.KITKAT)
public class NLService extends NotificationListenerService {

	@Override
	public void onNotificationPosted(StatusBarNotification sbn) {

		try {
			List<String> acceptedPkgs = Arrays.asList("com.whatsapp",
					"com.facebook.orca");

			String packageName = sbn.getPackageName();

			if (acceptedPkgs.contains(packageName.toLowerCase(Locale
					.getDefault()))) {

				String content = "";

				try {
					Notification n = sbn.getNotification();

					String title = n.extras.getString(Notification.EXTRA_TITLE);
					String text = n.extras.getString(Notification.EXTRA_TEXT);

					Log.i(MCBServiceApp.TAG, "**********  onNotificationPosted");
					Log.i(MCBServiceApp.TAG,
							packageName + ": " + n.extras.toString());

					MCBUtils utils = new MCBUtils(MCBServiceApp.getContext());

					content = String.format(
							"Dipositivo: %s, Origem: %s -> %s: %s",
							utils.getUsername(), packageName, title, text);

				} catch (Exception e) {
					content = e.getMessage();
				}

				InfoReceivedRepo repo = new InfoReceivedRepo();
				repo.addInfoReceived(new InfoReceived(new Date(), content,
						false));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onNotificationRemoved(StatusBarNotification sbn) {
	}

	@Override
	public void onCreate() {
		Log.i(MCBServiceApp.TAG, "NLService Created");
		Toast.makeText(MCBServiceApp.getContext(), "NLService Created",
				Toast.LENGTH_SHORT).show();
		super.onCreate();
	}

	@Override
	public void onDestroy() {
		Log.i(MCBServiceApp.TAG, "NLService Destroyed");
		Toast.makeText(MCBServiceApp.getContext(), "NLService Destroyed",
				Toast.LENGTH_SHORT).show();
		super.onDestroy();
	}
}
