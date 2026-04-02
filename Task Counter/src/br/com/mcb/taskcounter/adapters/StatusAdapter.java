package br.com.mcb.taskcounter.adapters;

import java.util.List;
import java.util.zip.Inflater;

import br.com.mcb.taskcounter.R;
import br.com.mcb.taskcounter.models.Status;

import android.R.raw;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class StatusAdapter extends ArrayAdapter<Status> {

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		LayoutInflater inflater = (LayoutInflater) getContext()
				.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		View v = inflater.inflate(R.layout.item_list_status, null);

		// TODO: Por os ícones dos status
		Status status = getItem(position);
		TextView ils_descricao = (TextView) v.findViewById(R.id.ils_descricao);
		ImageView ils_icon = (ImageView) v.findViewById(R.id.ils_icon);
		ils_icon.setImageResource(status.getIcon());
		ils_descricao.setText(status.getDescricao());
		return v;
	}

	public StatusAdapter(Context context, int textViewResourceId,
			List<Status> objects) {
		super(context, textViewResourceId, objects);
	}

}
