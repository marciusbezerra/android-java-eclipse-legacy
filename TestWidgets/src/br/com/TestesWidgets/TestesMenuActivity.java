package br.com.TestesWidgets;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class TestesMenuActivity extends Activity {
    /** Called when the activity is first created. */
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        
        setTitulo();
        
        Button btSoma = (Button)findViewById(R.id.btSomaNumeros);
        Button btCompras = (Button)findViewById(R.id.sc_bt_menu);
        Button btCalcSalario = (Button)findViewById(R.id.cs_bt_menu);
        Button btListaTelefonica = (Button)findViewById(R.id.lt_bt_menu);
        Button btVisImagens = (Button)findViewById(R.id.vi_bt_menu);
        Button btGallery = (Button)findViewById(R.id.vi_bt_galeria);
        Button btProgress = (Button)findViewById(R.id.menu_bt_testprogress);
        Button btDatePicker = (Button)findViewById(R.id.menu_bt_testdatepicker);
        Button btTimePicker = (Button)findViewById(R.id.menu_bt_testtimepicker);
        Button btCadastro = (Button)findViewById(R.id.menu_bt_cadastro);
        Button btTestMenu = (Button)findViewById(R.id.menu_bt_test_menu);
        Button btListaComImagens = (Button)findViewById(R.id.menu_bt_lista_com_imagens);
        Button btAtualizaInterface = (Button)findViewById(R.id.menu_bt_atualiza_interface);
        
        atribuiExemplo(btSoma, new Intent(TestesMenuActivity.this, 
				SomaNumeros.class));
        
        atribuiExemplo(btCompras, new Intent(TestesMenuActivity.this,
				SistemaDeCompras.class));      
        
        atribuiExemplo(btCalcSalario, new Intent(TestesMenuActivity.this,
        		CalculoDeSalario.class));      
        
        atribuiExemplo(btListaTelefonica, new Intent(TestesMenuActivity.this,
        		ListaTelefonica.class));       
        
        atribuiExemplo(btVisImagens, new Intent(TestesMenuActivity.this,
        		VisualizadorImagens.class));   
        
        atribuiExemplo(btGallery, new Intent(TestesMenuActivity.this,
        		Galeria.class));           

        atribuiExemplo(btProgress, new Intent(TestesMenuActivity.this,
        		TestProgress.class));
        
        atribuiExemplo(btDatePicker, new Intent(TestesMenuActivity.this,
        		TestDatePicker.class));           

        atribuiExemplo(btTimePicker, new Intent(TestesMenuActivity.this,
        		TestTimePicker.class));
        
        atribuiExemplo(btCadastro, new Intent(TestesMenuActivity.this,
        		Cadastro.class));
        
        atribuiExemplo(btTestMenu, new Intent(TestesMenuActivity.this,
        		TestMenu.class));
        
        atribuiExemplo(btListaComImagens, new Intent(TestesMenuActivity.this,
        		ListaComImagens.class));           

        atribuiExemplo(btAtualizaInterface, new Intent(TestesMenuActivity.this,
        		AtualizaInterfaceHandler.class));           
}

	private void setTitulo() {
		String appName = (String) getResources().getText(R.string.app_name);
        String appVersion;
		try {
			appVersion = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
		} catch (NameNotFoundException e) {
			appVersion = "1.0";
		}
        
        setTitle(appName + " " + appVersion);
	}

	private void atribuiExemplo(Button btSoma, final Intent i) {
		btSoma.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				startActivity(i);
			}
		});
	}
}