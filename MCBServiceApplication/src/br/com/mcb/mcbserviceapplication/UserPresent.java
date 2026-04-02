package br.com.mcb.mcbserviceapplication;

import java.util.List;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import br.com.mcb.mcbserviceapplication.db.InfoReceivedRepo;
import br.com.mcb.mcbserviceapplication.mail.SendInfoMail;
import br.com.mcb.mcbserviceapplication.model.InfoReceived;

public class UserPresent extends BroadcastReceiver {

	@Override
	public void onReceive(Context context, Intent intent) {

			new Thread() {
				public void run() {
					SendInfos();
				}
			}.start();

//		Intent n = new Intent(context, AService.class);
//		context.startService(n);
	}

	private void SendInfos() {
		InfoReceivedRepo repo = new InfoReceivedRepo();

		int max = 30;

		List<InfoReceived> list = null;
		try {
			list = repo.getAllInfoReceiveds(max);

			if (!list.isEmpty()) {
				if (SendInfoMail.Send(list)) {
					if (list.size() <= max)
						repo.deleteAllInfoReceived();
					else {
						for (InfoReceived infoReceived : list) {
							repo.deleteInfoReceived(infoReceived.getId());
							Log.i(MCBServiceApp.TAG, infoReceived.toString());
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
