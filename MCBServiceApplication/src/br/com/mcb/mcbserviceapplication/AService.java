package br.com.mcb.mcbserviceapplication;

import java.util.Date;

import br.com.mcb.mcbserviceapplication.db.InfoReceivedRepo;
import br.com.mcb.mcbserviceapplication.model.InfoReceived;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toast;

public class AService extends AccessibilityService {

	public AService() {
		super();
		Log.i(MCBServiceApp.TAG, "AService Creared");
		Toast.makeText(MCBServiceApp.getContext(), "AService Creared",
				Toast.LENGTH_SHORT).show();
	}

	@Override
	public void onDestroy() {
		Log.i(MCBServiceApp.TAG, "AService Destroyed");
		Toast.makeText(MCBServiceApp.getContext(), "AService Destroyed",
				Toast.LENGTH_SHORT).show();
		super.onDestroy();
	}

	@Override
	public void onAccessibilityEvent(AccessibilityEvent event) {

		if (event.getEventType() == AccessibilityEvent.TYPE_NOTIFICATION_STATE_CHANGED) {
			InfoReceivedRepo repo = new InfoReceivedRepo();
			final String packagename = String.valueOf(event.getPackageName());
			final String text = String.valueOf(event.getText());
			final String content = String
					.valueOf(event.getContentDescription());
			repo.addInfoReceived(new InfoReceived(new Date(), packagename
					+ ": " + text + ": " + content, false));
		}

	}

	@Override
	protected void onServiceConnected() {
		AccessibilityServiceInfo info = new AccessibilityServiceInfo();
		info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC;
		info.eventTypes = AccessibilityEvent.TYPE_NOTIFICATION_STATE_CHANGED;
		info.notificationTimeout = 100;
		info.packageNames = null;
		info.feedbackType = AccessibilityServiceInfo.DEFAULT;
		this.setServiceInfo(info);
	}

	@Override
	public void onInterrupt() {
	}
}