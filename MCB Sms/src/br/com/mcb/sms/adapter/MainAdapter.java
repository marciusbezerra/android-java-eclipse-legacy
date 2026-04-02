package br.com.mcb.sms.adapter;

import java.util.List;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import br.com.mcb.sms.R;
import br.com.mcb.sms.model.Sms;

public class MainAdapter extends ArrayAdapter<Sms> {
	
	private LayoutInflater inflater;
	private TextView txtOc;
	private TextView txtCliente;

	public MainAdapter(Context context, int textViewResourceId,
			List<Sms> objects) {
		super(context, textViewResourceId, objects);
	}
	
	@Override
	public View getView(int position, View view, ViewGroup parent) {
		inflater = LayoutInflater.from(getContext());
		view = inflater.inflate(R.layout.list_main_item, null);
		
		txtOc = (TextView)view.findViewById(R.id.list_main_item_txt_oc);
		txtCliente = (TextView)view.findViewById(R.id.list_main_item_txt_cliente);
		
		Sms sms = getItem(position);
		
		txtOc.setText(Integer.toString(sms.getCodigo()));
		txtCliente.setText(sms.getCliente().getNome());
		
		return view;
	}

}
