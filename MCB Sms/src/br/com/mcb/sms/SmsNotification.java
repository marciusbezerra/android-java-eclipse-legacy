package br.com.mcb.sms;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

public class SmsNotification {
	
	private Context context;
	
	public SmsNotification(Context context) {
		this.context = context;
	}
	
	@SuppressLint("NewApi")
	public void createNotification(Class<?> intentDestino, String telefone, String mensagem) {
		Intent intent = new Intent(context, intentDestino);
		PendingIntent pendingIntent = PendingIntent.getActivity(context, 0,
				intent, 0);
		Notification notification = new Notification.Builder(context)
				.setContentTitle("Nova SMS de " + telefone)
				.setContentText(mensagem)
				.setSmallIcon(R.drawable.ic_launcher)
				.setContentIntent(pendingIntent)
				//.addAction(R.drawable.ic_launcher, "Ler", pendingIntent)
				.build();
		NotificationManager notificationManager = (NotificationManager) context
				.getSystemService(Context.NOTIFICATION_SERVICE);
		// Apaga automaticamente a notificação após o clique
		notification.flags |= Notification.FLAG_AUTO_CANCEL;
		notificationManager.notify(0, notification);
	}
}
