package br.com.mcb.taskcounter;

import java.util.ArrayList;

import br.com.mcb.taskcounter.adapters.StatusAdapter;
import br.com.mcb.taskcounter.models.Status;
import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.NumberPicker;
import android.widget.Spinner;

public class MainActivity extends Activity {

//	 TODO: Passos para o início do projeto:
	
//	 DONE: É preciso encontrar ícones melhores para as telas 
//	 DONE: É preciso desenhar antes todas as telas 
//	 DONE: Local para inclusão da tarefa com seu tempo estimado 
//	 TODO: Lista de tarefas com sua hora de início, seu tempo estimado, tempo decorrido 
//	 TODO: Deve ser possível editar o tempo e a descrição da tarefa 
//	 TODO: Deve ser possível mudar o status de uma tarefa 
//	 TODO: Deve ser possível iniciar, pausar e remover uma tarefa 
//	 TODO: Deve ser possível visualizar o tempo total das tarefas, o tempo total decorrido das tarefas e a previsão de término das tarefas 
//	 TODO: Deve ser possível filtrar tarefas por Status 
//	 TODO: Copiar o código C# traduzindo para JAVA 
//	 TODO: É preciso pensar em um design melhor para as telas 
//	 TODO: É preciso ter o filtro TODOS para as tarefas 
//	 TODO: É preciso pensar em como vai ficar questão do dia seguinte (com tarefas em andamento) 
//	 TODO: Exibir o diálogo de edição da tarefa em formato Custom Dialog (http://www.mkyong.com/android/android-custom-dialog-example/)
//   TODO: O Layout de total de tempo para termino deve aparecer no rodapé da tela
//   TODO: Na lista de filtro de status, o ícone do status está ficando muito perto do texto
//   TODO: É preciso pensar numa maneira de zerar os conometros, já que a aplicação pode ficar em execução por dias
//   TODO: Possibilar a ordenação das tarefas arrastando-as	
//   TODO: A cor azul no rotapé, com as totalizações foi posta propositalmente, para evitar esquecimento da terceira cor escolhida, deve ser modificada para laranja assim que não for mais necessária

	ArrayList<Status> list;
	StatusAdapter adapter;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);

		// TODO: Corrigir o texto da barra de título das janelas
		// TODO: Criar o recurso de sugestões
		setContentView(R.layout.activity_main);

		Spinner spinner = (Spinner) findViewById(R.id.am_status);

		list = new ArrayList<Status>();

		// TODO: Traduzir também para o inglês
		list.add(new Status("EA", R.drawable.em_andamento, "Em andamento"));
		list.add(new Status("OK", R.drawable.completa, "Completa"));
		list.add(new Status("CA", R.drawable.cancelada, "Cancelada"));
		list.add(new Status("EE", R.drawable.em_espera, "Em espera"));

		adapter = new StatusAdapter(this,
				android.R.layout.simple_spinner_dropdown_item, list);

		spinner.setAdapter(adapter);
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		getMenuInflater().inflate(R.menu.activity_main, menu);
		return true;
	}

	@Override
	public boolean onMenuItemSelected(int featureId, MenuItem item) {

		switch (item.getItemId()) {
			case R.id.menu_add:
				Intent editTask = new Intent(this, EditTask.class);
				startActivity(editTask);
				break;
			case R.id.menu_creditos:
				Intent about = new Intent(this, AboutActivity.class);
				startActivity(about);
				break;
		}

		return super.onMenuItemSelected(featureId, item);
	}
}
