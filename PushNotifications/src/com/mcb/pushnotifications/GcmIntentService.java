package com.mcb.pushnotifications;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

import com.google.android.gms.gcm.GoogleCloudMessaging;

import android.app.IntentService;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.app.NotificationCompat;
import android.util.Log;

public class GcmIntentService extends IntentService {

	public final int NOTIFICATION_ID = 1;
	private NotificationManager notificationManager;
	NotificationCompat.Builder builder;
	
	public GcmIntentService() {
		super("GcmIntentService");
	}

	@Override
	protected void onHandleIntent(Intent intent) {
		Bundle extras = intent.getExtras();
		GoogleCloudMessaging gcm = GoogleCloudMessaging.getInstance(this);
		String messageType = gcm.getMessageType(intent);
		
		if (!extras.isEmpty()) {
			if (GoogleCloudMessaging.MESSAGE_TYPE_SEND_ERROR.equals(messageType)) {
				sendNotification("Send Error: "+extras.toString());
			} else if (GoogleCloudMessaging.MESSAGE_TYPE_DELETED.equals(messageType)) {
				sendNotification("Deleted messages on server: "+extras.toString());
			} else if (GoogleCloudMessaging.MESSAGE_TYPE_MESSAGE.equals(messageType)) {
				for (int i=0;i<5;i++) {
					Log.i(MainActivity.TAG, "Trabalhando... " + (i+1) + "/5 @ " + SystemClock.elapsedRealtime());
					try {
						Thread.sleep(5000);
					} catch(InterruptedException e) {}
				}
				Log.i(MainActivity.TAG, "Trabalho completado @ " + SystemClock.elapsedRealtime());
				try {
					sendNotification(URLDecoder.decode(extras.getString("payload"), "UTF-8"));
				} catch (UnsupportedEncodingException e) {
					sendNotification(e.getMessage());
					e.printStackTrace();
				}
			}
		}
		GcmBroadcastReceiver.completeWakefulIntent(intent);
	}

	private void sendNotification(String msg) {
		notificationManager = (NotificationManager)getSystemService(Context.NOTIFICATION_SERVICE);
		Intent intent = new Intent(this, MainActivity.class);
		intent.putExtra("MSG", msg);
		PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_CANCEL_CURRENT);
		builder = new NotificationCompat.Builder(this)
		.setSmallIcon(R.drawable.ic_launcher)
		.setContentTitle("Notificação GCM")
		.setStyle(new NotificationCompat.BigTextStyle().bigText(msg))
		.setContentText(msg)
		.setDefaults(-1);
		
		builder.setContentIntent(pendingIntent);
		notificationManager.notify(NOTIFICATION_ID, builder.build());
	}

}
