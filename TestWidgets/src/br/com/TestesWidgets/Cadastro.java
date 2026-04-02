package br.com.TestesWidgets;

import br.com.TestesWidgets.Cadastro.Registro;
import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class Cadastro extends Activity {

	public class Registro {

		public String Nome;
		public String Profissao;
		public String Idade;
		public Registro Anterior;
		public Registro Proximo;

	}

	Registro pri, reg, ult, aux;
	EditText edNome, edProf, edIdade;
	int numReg, pos;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		numReg = 0;
		pri = ult = null;
		carregaTelaPrincipal();
	}

	void carregaTelaPrincipal() {
		setContentView(R.layout.primeiro_cadastro);

		Button btCadPessoa = (Button) findViewById(R.id.bt_cadastrar_pessoa);
		Button btListPessoa = (Button) findViewById(R.id.bt_listar_pessoas);

		btCadPessoa.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				carregaTelaCadastro();
			}
		});

		btListPessoa.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				carretaTelaListagem();
			}
		});
	}

	protected void carretaTelaListagem() {
		if (numReg == 0) {
			showMessage("Nenhum registro cadastrado!", "Aviso");
			carregaTelaPrincipal();
			return;
		}
		setContentView(R.layout.pessoa_listar);
		pos = 1;
		aux = pri;
		
		fillData();
		
		Button btMenu = (Button) findViewById(R.id.bt_cadastro_menu);
		Button btAnterior = (Button) findViewById(R.id.bt_cadastro_anterior);
		Button btProximo = (Button) findViewById(R.id.bt_cadastro_proximo);
		
		btMenu.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View v) {
				carregaTelaPrincipal();
			}
		});
		
		btAnterior.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View v) {
				if (pos == 1)
					return;
				
				pos--;
				aux = aux.Anterior;
				fillData();
				
			}
		});
		
		btProximo.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View v) {
				if (pos == numReg)
					return;
				
				pos++;
				aux = aux.Proximo;
				fillData();
			}
		});
	}

	private void fillData() {
		TextView txNome = (TextView) findViewById(R.id.cadastro_txt_nome);
		TextView txProfissao = (TextView) findViewById(R.id.cadastro_txt_profissao);
		TextView txIdade = (TextView) findViewById(R.id.cadastro_txt_idade);
		
		txNome.setText(aux.Nome);
		txProfissao.setText(aux.Profissao);
		txIdade.setText(aux.Idade);
	}

	protected void carregaTelaCadastro() {
		setContentView(R.layout.pessoa_edicao);

		Button btSalvar = (Button) findViewById(R.id.bt_cadastro_salvar);
		Button btCancelar = (Button) findViewById(R.id.bt_cadastro_cancelar);

		btSalvar.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				try {
					reg = new Registro();

					edNome = (EditText) findViewById(R.id.cadastro_edit_nome);
					edProf = (EditText) findViewById(R.id.cadastro_edit_profissao);
					edIdade = (EditText) findViewById(R.id.cadastro_edit_idade);

					reg.Nome = edNome.getText().toString().toUpperCase();
					reg.Profissao = edProf.getText().toString().toUpperCase();
					reg.Idade = edIdade.getText().toString().toUpperCase();

					if (pri == null)
						pri = reg;

					reg.Anterior = ult;

					if (ult == null)
						ult = reg;
					else {
						ult.Proximo = reg;
						ult = reg;
					}

					numReg++;
					showMessage("Cadastro efetuado com sucesso!", "Aviso");
					carregaTelaPrincipal();

				} catch (Exception e) {
					showMessage(e.getMessage(), "Erro");
				}
			}
		});
		
		btCancelar.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View v) {
				carregaTelaPrincipal();
			}
		});

	}

	private void showMessage(String msg, String titulo) {
		AlertDialog.Builder dlg = new AlertDialog.Builder(Cadastro.this);
		dlg.setTitle(titulo);
		dlg.setMessage(msg);
		dlg.setNeutralButton("OK", null);
		dlg.show();
	}

}
