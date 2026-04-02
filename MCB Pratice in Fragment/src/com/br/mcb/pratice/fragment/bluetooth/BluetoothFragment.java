package com.br.mcb.pratice.fragment.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.br.mcb.pratice.fragment.R;
import com.br.mcb.pratice.fragment.bluetooth.BluetoothBroadcastReceiver;
import com.br.mcb.pratice.fragment.bluetooth.IBluetoothListener;

public class BluetoothFragment extends Fragment implements IBluetoothListener {

	private static final String TAG = "BuscaBluetooth";
	private BluetoothBroadcastReceiver bluetoothBroadcastReceiver;
	private ArrayAdapter<String> arrayAdapter;

	public class ListDevices extends Thread {

		private Context context;
		private IBluetoothListener listener;

		public ListDevices(Context context, IBluetoothListener listener) {
			this.context = context;
			this.listener = listener;
		}

		@Override
		public void run() {
			Integer i = 1;
			try {
				String msg = "Habilitando Bluetooth...";
				if (!bluetoothBroadcastReceiver.GetBluetoothHabilitado()) {
					arrayAdapter.add("Bluetooth inabilitado...");
					arrayAdapter.add(msg);

					while ((i<=10) && (!bluetoothBroadcastReceiver.GetBluetoothHabilitado())) {
						bluetoothBroadcastReceiver.SetBluetoothHabilitado();
						sleep(500);
						arrayAdapter.remove(msg);
						msg = "Bluetooth inabilitado...(" + i.toString() + "/10)";
						arrayAdapter.insert(msg, arrayAdapter.getCount());
						i++;
					}
				}
				bluetoothBroadcastReceiver.StartFindDevices(context, listener);
			} catch (Exception e) {
				Toast.makeText(context, "Erro:" + e.getMessage(),
						Toast.LENGTH_LONG).show();
			}
		}
	}

	public BluetoothFragment() {
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}
	
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {

		View bluetoothView = inflater.inflate(R.layout.fragment_bluetooth,
				container, false);

		arrayAdapter = new ArrayAdapter<String>(getActivity(),
				android.R.layout.simple_expandable_list_item_1);

		ListView listView = (ListView) bluetoothView
				.findViewById(R.id.bluetooth_listView);
		listView.setAdapter(arrayAdapter);

		try {
			bluetoothBroadcastReceiver = new BluetoothBroadcastReceiver(this);
			ListDevices listDevices = new ListDevices(getActivity(), this);
			listDevices.run();
		} catch (Exception e) {
			Log.e(TAG, "ERRO: ", e);
		}

		return bluetoothView;
	}

	public void Action(String action) {
		if (action.compareTo(ACTION_DISCOVERY_STARTED) == 0) {
			arrayAdapter.add("- Busca iniciada...");
		} else if (action.compareTo(ACTION_DISCOVERY_FINISHED) == 0) {
			preencheLista();
			arrayAdapter.add("Desabilitando Bluetooth...");
			try {
				bluetoothBroadcastReceiver.SetBluetoothDeshabilitado();
			} catch (Exception e) {
				Log.e(TAG, "ERRO: ", e);
			}
			arrayAdapter.add("- Final da busca!");
		}
	}

	private void preencheLista() {
		for (BluetoothDevice device : bluetoothBroadcastReceiver
				.getDispositivos()) {
			arrayAdapter.add(device.getName() + "\n" + device.getAddress());
		}
	}
}