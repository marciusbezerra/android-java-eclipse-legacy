package com.br.mcb.pratice.fragment;

import java.io.File;
import java.io.IOException;

import com.br.mcb.utils.io.Files;
import com.br.mcb.utils.ui.Dialogs;

import jxl.Workbook;
import jxl.demo.Write;
import jxl.write.Formula;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class JExcelFragment extends Fragment {

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {

		final View view = inflater.inflate(R.layout.fragment_jexcel, container,
				false);

		Button buttonCriar = (Button) view.findViewById(R.id.buttonCriar);

		buttonCriar.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				EditText editTextoA = (EditText) view
						.findViewById(R.id.editTextoA);
				EditText editTextoB = (EditText) view
						.findViewById(R.id.editTextoB);
				EditText editTextoC = (EditText) view
						.findViewById(R.id.editTextoC);

				// Baixar a biblioteca: http://jexcelapi.sourceforge.net/
				// Na raiz do projeto adicionar uma pasta chamada lib, e dentro
				// dela colocar o arquivo jxl.jar que está no zip da biblioteca.
				// Clicar com o botão direito sobre o arquivo da biblioteca e
				// selecionar Build Path > Add to Build Path.
				// Em seguida, clique com o botão direito sobre o projeto e
				// selecione Build Path > Configure Build Path. Na janela que
				// for exibida, na aba Order and Export, marque a biblioteca
				// jxl.jar.

				// Esse método fará com que, se a aplicação for excluída, os
				// arquivos da mesma também sejam.
				// Caso não queira que isso aconteça, você pode usar o método
				// Environment.getExternalStorageDirectory()
				// que salvará o arquivo na raiz do cartão de memória
				File file = new File(getActivity().getExternalFilesDir(null),
						"Planilha.xls");

				WritableWorkbook wb = null;
				try {
					wb = Workbook.createWorkbook(file);
				} catch (IOException e) {
					e.printStackTrace();
				}

				wb.createSheet("Planhilha", 0);

				WritableSheet plan = wb.getSheet(0);

				jxl.write.Number numberA = new jxl.write.Number(0, 0, Double
						.parseDouble(editTextoA.getText().toString()));
				jxl.write.Number numberB = new jxl.write.Number(0, 1, Double
						.parseDouble(editTextoB.getText().toString()));
				jxl.write.Number numberC = new jxl.write.Number(0, 2, Double
						.parseDouble(editTextoC.getText().toString()));

				try {
					plan.addCell(numberA);
					plan.addCell(numberB);
					plan.addCell(numberC);
				} catch (RowsExceededException e) {
					e.printStackTrace();
				} catch (WriteException e) {
					e.printStackTrace();
				}

				try {
					wb.write();
					wb.close();
				} catch (IOException e) {
					e.printStackTrace();
				} catch (WriteException e) {
					e.printStackTrace();
				}

				Dialogs.showMessage(
						"Planilha Microsoft Excel criada com sucesso!",
						"Atenção", getActivity());

				// Exibe a planilha no programa padrão
				try {
					Intent i = Files.getFileDefaultViewIntent(
							Uri.fromFile(file), getActivity());
					if (i != null) {
						// TODO: Precisa?
						// i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
						// i.setAction(Intent.ACTION_VIEW);
						startActivity(i);
					}
				} catch (ActivityNotFoundException e) {
					Dialogs.showMessage(
							"Não existe app associada à planilha instalada!\b\b"
									+ e.getMessage(), "Erro", getActivity());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});

		// TODO Auto-generated method stub
		return view;
	}
}
