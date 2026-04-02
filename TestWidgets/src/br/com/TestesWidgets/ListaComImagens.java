package br.com.TestesWidgets;

import java.util.ArrayList;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

public class ListaComImagens extends Activity implements OnItemClickListener {

	public class ItemListView {
		
		private String texto;
		private int iconRId;

		public String getTexto() {
			return texto;
		}

		public void setTexto(String texto) {
			this.texto = texto;
		}

		public int getIconRId() {
			return iconRId;
		}

		public void setIconRId(int iconRId) {
			this.iconRId = iconRId;
		}

		public ItemListView(String texto, int iconRId) {
			this.texto = texto;
			this.iconRId = iconRId;
		}
	}
	
	public class AdapterListView extends BaseAdapter {
		
		private LayoutInflater mInflater;
		private ArrayList<ItemListView> itens;
		
		public AdapterListView(Context context, ArrayList<ItemListView> itens) {
			this.itens = itens;
			mInflater = LayoutInflater.from(context);
		}

		@Override
		public int getCount() {
			return itens.size();
		}

		@Override
		public ItemListView getItem(int position) {
			return itens.get(position);
		}

		@Override
		public long getItemId(int position) {
			return position;
		}

		@Override
		public View getView(int position, View convertView, ViewGroup parent) {
			ItemListView item = itens.get(position);
			convertView = mInflater.inflate(R.layout.lista_com_imagens_item, null);
			
			((TextView) convertView.findViewById(R.id.lcii_text)).setText(item.getTexto());
			((ImageView) convertView.findViewById(R.id.lcii_image_view)).setImageResource(item.getIconRId());
			
			return convertView;
		}
	
	}
	
	private ListView listView;
	private AdapterListView adapterListView;
	private ArrayList<ItemListView> itens;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.lista_com_imagens);
		listView = (ListView) findViewById(R.id.lci_lista);
		listView.setOnItemClickListener(this);
		createListView();
	}

	private void createListView() {
		itens = new ArrayList<ItemListView>();
		
		ItemListView item1 = new ItemListView("Isaac Neto", R.drawable.img1);
		ItemListView item2 = new ItemListView("Paula Fernandez", R.drawable.img2);
		ItemListView item3 = new ItemListView("Andressa Lima", R.drawable.img3);
		ItemListView item4 = new ItemListView("Antonia da Silva", R.drawable.img4);
		
		itens.add(item1);
		itens.add(item2);
		itens.add(item3);
		itens.add(item4);
		
		adapterListView = new AdapterListView(this, itens);
		listView.setAdapter(adapterListView);
		//cor quando a lista é selecionada para rolagem
		listView.setCacheColorHint(Color.TRANSPARENT);
	}

	@Override
	public void onItemClick(AdapterView<?> a, View v, int i, long l) {
		ItemListView item = adapterListView.getItem(i);
		Toast.makeText(this, "Você clicou em: " + item.getTexto(), Toast.LENGTH_SHORT).show();
	}
	
	

}
