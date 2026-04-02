package com.br.mcb.pratice.fragment.bluetooth;

import java.util.ArrayList;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

public class BluetoothBroadcastReceiver extends BroadcastReceiver {

	private IBluetoothListener listener;
	private ArrayList<BluetoothDevice> lista;
	private BluetoothAdapter dispositivo;

	public BluetoothBroadcastReceiver(IBluetoothListener listener) {
		this.listener = listener;
		this.lista = new ArrayList<BluetoothDevice>();
		this.dispositivo = BluetoothAdapter.getDefaultAdapter();
	}

	public BluetoothAdapter GetDispositivo() {
		return this.dispositivo;
	}

	public void SetBluetoothHabilitado() throws Exception {

		ChecaDispositivo();

		// Habilitando o bluetooth caso esteja desabilitado
		if (!this.dispositivo.isEnabled()) {
			this.dispositivo.enable();
		}
	}

	public Boolean GetBluetoothHabilitado() throws Exception {
		ChecaDispositivo();
		return this.dispositivo.isEnabled();
	}

	public void SetBluetoothDeshabilitado() throws Exception {
		ChecaDispositivo();
		this.dispositivo.disable();
	}

	public void ChecaDispositivo() throws Exception {
		if (this.dispositivo == null)
			throw new Exception("Nenhum dispositivo bluetooth encontrado!");
	}

	public void StartFindDevices(Context context,
			IBluetoothListener listener) throws Exception {

		SetBluetoothHabilitado();

		// Registrando os Broadcasts necessários para a busca de
		// dispositivos
		IntentFilter filterFound = new IntentFilter(
				IBluetoothListener.ACTION_FOUND);
		IntentFilter filterStarted = new IntentFilter(
				IBluetoothListener.ACTION_DISCOVERY_STARTED);
		IntentFilter filterFinished = new IntentFilter(
				IBluetoothListener.ACTION_DISCOVERY_FINISHED);

		context.registerReceiver(this, filterFound);
		context.registerReceiver(this, filterStarted);
		context.registerReceiver(this, filterFinished);

		// Iniciando a busca e retornando a classe instanciada
		this.dispositivo.startDiscovery();
	}

	public ArrayList<BluetoothDevice> getDispositivos() {
		return this.lista;
	}

	@Override
	public void onReceive(Context context, Intent intent) {
		String action = intent.getAction();

		// se encontrar o dispositivo
		if (action.compareTo(BluetoothDevice.ACTION_FOUND) == 0) {

			BluetoothDevice device = intent
					.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE);

			// se já estiver na lista, não faz nada
			if (lista.contains(device))
				return;

			lista.add(device);

		} else if (action
				.compareTo(BluetoothAdapter.ACTION_DISCOVERY_FINISHED) == 0) {
			// SEMPRE FAZER ISSO QUANDO TERMINAR DE USAR UM BROADCAST!
			context.unregisterReceiver(this);
		}

		if (listener != null) {
			// se um listener foi definido, aviso a quem está gerenciando
			listener.Action(action);
		}
	}
}

