package br.com.TestesWidgets;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

public class TestMenu extends Activity {
	
	private static final int ABRIR = Menu.FIRST;
	private static final int SALVAR = Menu.FIRST+1;
	private static final int FERRAMENTAS = Menu.FIRST+2;
	private static final int PERSONALIZAR = Menu.FIRST+3; 

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.test_menu);
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		menu.add(0, ABRIR, 0, "Abrir");
		menu.add(0, SALVAR, 0, "Salvar");
		
		SubMenu outros = menu.addSubMenu("Outros");
		
		outros.add(0, FERRAMENTAS, 0, "Ferramentas");
		outros.add(0, PERSONALIZAR, 0, "Personalizar");
		
		return super.onCreateOptionsMenu(menu);
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		switch (item.getItemId()) {
		case ABRIR:
			return true;
		case SALVAR:
			return true;
		case FERRAMENTAS:
			return true;
		case PERSONALIZAR:
			return true;
		default:
			return super.onOptionsItemSelected(item);	
		}
		
	}
	
	

}
