package com.vitison.trumobile;

import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.InputType;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.TimePicker;

import com.vitison.trumobile.connection.CallWSWrapper;
import com.vitison.trumobile.connection.Connection;
import com.vitison.trumobile.connection.Treatment;
import com.vitison.util.DateFormatUtil;
import com.vitison.util.Paginator;
import com.vitson.constants.ScaleConstants;

/**
 * <p>
 *  Class to implement the exit scale editing screen
 * </p>
 */
public class ExitScaleActivity extends PaginatorActivity {
	
	/** activity's handler instance */
	private Handler handler = new Handler(){

		@Override
		public void handleMessage(Message msg) {
			super.handleMessage(msg);
			if(msg.what == 100) {
				Treatment.toastMessage(getApplicationContext(), getString(R.string.msg_timeout));
			} else if(msg.what == 200){
				motivosField.setAdapter((ArrayAdapter<String>) msg.obj);
				
				/* set the default value accordingly to the set preference */
				String value = prefs.getString(ScaleConstants.DEFAULT_MOTIV_PREF_ID, "");
				if(!value.equals("")){
					for(int i=0;i<((ArrayAdapter<String>) msg.obj).getCount();i++){
						if(value.equals(motivosField.getItemAtPosition(i).toString())){
							motivosField.setSelection(i);
							break;
						}
					}
				}
				
			} else if(msg.what == 300){
				locaisField.setAdapter((ArrayAdapter<String>) msg.obj);
				
				/* set the default value accordingly to the set preference */
				String value = prefs.getString(ScaleConstants.DEFAULT_LOCAL_PREF_ID, "");
				if(!value.equals("")){
					for(int i=0;i<((ArrayAdapter<String>) msg.obj).getCount();i++){
						if(value.equals(locaisField.getItemAtPosition(i).toString())){
							locaisField.setSelection(i);
							break;
						}
					}
				}
			} else if(msg.what == 400){
				tpOcorMotorField.setAdapter((ArrayAdapter<String>) msg.obj);
				tpOcorCobrField.setAdapter((ArrayAdapter<String>) msg.obj);
				
				/* set the default value accordingly to the set preference */
				String value = prefs.getString(ScaleConstants.DEFAULT_TYPE_OCCUR_PREF_ID, "");
				if(!value.equals("")){
					for(int i=0;i<((ArrayAdapter<String>) msg.obj).getCount();i++){
						if(value.equals(tpOcorMotorField.getItemAtPosition(i).toString())){
							tpOcorMotorField.setSelection(i);
							tpOcorCobrField.setSelection(i);
							break;
						}
					}
				}
			}
		}
	};
	
	private ProgressDialog progressDialog = null;
	private Spinner motivosField;
	private Spinner locaisField;
	private Spinner tpOcorMotorField;
	private Spinner tpOcorCobrField;
	private Spinner acaoMotorEscalField;
	private Spinner acaoMotorSubstField;
	private Spinner acaoCobrEscalField;
	private Spinner acaoCobrSubstField;
	private Spinner acaoVeicEscalField;
	private Spinner acaoVeicSubstField;
	private EditText horInicioField;
	private EditText horFinalField;
	private EditText codVeicField;
	private EditText codVeicSubstField;
	private EditText motorField;
	private EditText cobradorField;
	private EditText motorSubstField;
	private EditText cobrSubstField;
	private EditText viagensPerdField;
	private EditText obsField;
	private Button searchVeiculoBt;
	private Button cancelBt;
	private Button saveBt;
	private String escalaMatriz = "";
	private String horFinalEscalado = "";
	private String horInicioEscalado = "";
	private String codMotorEscalado = "";
	private String codCobrEscalado = "";
	private String codTabelaEscalado = "";
	private String codLinhaEscalado = "";
	private String codSeqEscalado = "";
	private String codMotorSubst = "";
	private String codCobrSubst = "";
	private String codTabelaSubst = "";
	private String codLinhaSubst = "";
	private String codSeqSubst = "";
	private String turnoSubst = "1";
	private TextView linhaMotorView;
	private TextView tblMotorView;
	private TextView seqMotorView;
	private TextView linhaCobrView;
	private TextView tblCobrView;
	private TextView seqCobrView;
	private TextView linhaVeicView;
	private TextView tblVeicView;
	private TextView seqVeicView;
	private String currentDate;
	private View currentView;
	private HashMap<String, String> motivosHash = new HashMap<String, String>();
	private HashMap<String, String> locaisHash = new HashMap<String, String>();
	private HashMap<String, String> tipoOccorrenciaHash = new HashMap<String, String>();
	static final int BEGIN_TIME_DIALOG_ID = 0;
	static final int MOTORISTA_DIALOG_ID = 1;
	static final int COBRADOR_DIALOG_ID = 2;
	static final int VEICULO_DIALOG_ID = 3;
	static final int END_TIME_DIALOG_ID = 4;
	private Vector<View> tableViewVec = new Vector<View>();
	private Dialog currentDialog = null;
	private byte currentSearchType;
	private Vector<HashMap<String, Object>> scaleData = new Vector<HashMap<String, Object>>();
	private int currentDialogID;
	private int pageSize = 10;
	
	/** variables for dialog's search button, pagination labels and pagination buttons */
	private EditText search;
	private Button searchBt;
	private Button previoustBt;
	private Button nextBt;
	private Button firstPageBt;
	private Button lastPagetBt;
	private TextView resultsLbl;
	private volatile boolean loadCancelled;
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		
		setContentView(R.layout.exit_scale);
		
		// handle the initial activity values
		Intent intent = getIntent();
		Bundle bundle = intent.getExtras();
		
		horInicioField = (EditText) this.findViewById(R.id.fld_datetime_begin);
		horInicioField.setCursorVisible(false);
		horInicioField.setKeyListener(null);
		horFinalField = (EditText) this.findViewById(R.id.fld_datetime_end);
		horFinalField.setCursorVisible(false);
		horFinalField.setKeyListener(null);
		codVeicField = (EditText) this.findViewById(R.id.fld_code_veiculo);
		codVeicField.setCursorVisible(false);
		codVeicField.setKeyListener(null);
		codVeicSubstField = (EditText) this.findViewById(R.id.fld_code_veiculo_sub);
		motorField = (EditText) this.findViewById(R.id.fld_cod_motorista);
		motorField.setCursorVisible(false);
		motorField.setKeyListener(null);
		cobradorField = (EditText) this.findViewById(R.id.fld_cod_cobrador);
		cobradorField.setCursorVisible(false);
		cobradorField.setKeyListener(null);
		motorSubstField = (EditText) this.findViewById(R.id.fld_cod_motorista_sub);
		motorSubstField.setCursorVisible(false);
		motorSubstField.setKeyListener(null);
		cobrSubstField = (EditText) this.findViewById(R.id.fld_cod_cobrador_sub);
		cobrSubstField.setCursorVisible(false);
		cobrSubstField.setKeyListener(null);
		
		viagensPerdField = (EditText) this.findViewById(R.id.fld_viagem_perdidas);
		viagensPerdField.setInputType(InputType.TYPE_CLASS_NUMBER);
		obsField = (EditText) this.findViewById(R.id.fld_observacoes);
		
		linhaMotorView = (TextView) this.findViewById(R.id.fld_lin_motorista);
		tblMotorView = (TextView) this.findViewById(R.id.fld_tbl_motorista);
		seqMotorView = (TextView) this.findViewById(R.id.fld_peg_motorista);
		
		linhaCobrView = (TextView) this.findViewById(R.id.fld_lin_cobrador);
		tblCobrView = (TextView) this.findViewById(R.id.fld_tbl_cobrador);
		seqCobrView = (TextView) this.findViewById(R.id.fld_peg_cobrador);
		
		linhaVeicView = (TextView) this.findViewById(R.id.fld_lin_veiculo);
		tblVeicView = (TextView) this.findViewById(R.id.fld_tbl_veiculo);
		seqVeicView = (TextView) this.findViewById(R.id.fld_peg_veiculo);
		
		if(bundle != null){
			HashMap<String, String> values = (HashMap<String, String>) bundle.getSerializable(ScaleConstants.PARAMETROS);
			if(values != null){
				horInicioField.setText(values.get(ScaleConstants.HORARIO_INICIO).toString());
				horFinalField.setText(values.get(ScaleConstants.HORARIO_FINAL).toString());
				
				codVeicField.setText(values.get(ScaleConstants.VEI_CODIGO_ESCALADO).toString());
				
				motorField.setText(values.get(ScaleConstants.EPG_NOMEMOT_ESCALADO).toString());
				codMotorEscalado = values.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO).toString();
				
				cobradorField.setText(values.get(ScaleConstants.EPG_NOMECOB_ESCALADO).toString());
				codCobrEscalado = values.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO).toString();
				
				escalaMatriz = values.get(ScaleConstants.EMT_CODIGO).toString();
				
				codTabelaEscalado = values.get(ScaleConstants.TBL_CODIGO_ESCALADO).toString();
				codLinhaEscalado = values.get(ScaleConstants.LIN_ESCALADO).toString();
				codSeqEscalado = values.get(ScaleConstants.SEQUENCIAL_ESCALADO).toString();
				
				currentDate = this.getSharedPreferences(ScaleConstants.PREFERENCIAS_CONF, Context.MODE_PRIVATE).getString(ScaleConstants.DATE_FLD, "");
				
				horInicioEscalado = currentDate+"T"+horInicioField.getText().toString()+":00Z";
				horFinalEscalado =  currentDate+"T"+horFinalField.getText().toString()+":00Z";
			}
		}
		
		tblMotorView.setText(codTabelaEscalado);
		linhaMotorView.setText(codLinhaEscalado);
		seqMotorView.setText(codSeqEscalado);
		
		tblCobrView.setText(codTabelaEscalado);
		linhaCobrView.setText(codLinhaEscalado);
		seqCobrView.setText(codSeqEscalado);
		
		tblVeicView.setText(codTabelaEscalado);
		linhaVeicView.setText(codLinhaEscalado);
		seqVeicView.setText(codSeqEscalado);
		
		motivosField = (Spinner) this.findViewById(R.id.fld_motivo_veiculo);
		locaisField = (Spinner) this.findViewById(R.id.fld_local);
		tpOcorMotorField = (Spinner) this.findViewById(R.id.fld_ocorrencia_motorista);
		tpOcorCobrField = (Spinner) this.findViewById(R.id.fld_ocorrencia_cobrador);
		searchVeiculoBt = (Button) this.findViewById(R.id.btn_search_veiculo);
		cancelBt = (Button) this.findViewById(R.id.btn_cancel);
		saveBt = (Button) this.findViewById(R.id.btn_save);
		
		acaoMotorEscalField = (Spinner) this.findViewById(R.id.fld_action_motorista);
		acaoMotorSubstField = (Spinner) this.findViewById(R.id.fld_action_motorista_sub);
		acaoCobrEscalField = (Spinner) this.findViewById(R.id.fld_action_cobrador);
		acaoCobrSubstField = (Spinner) this.findViewById(R.id.fld_action_cobrador_sub);
		acaoVeicEscalField = (Spinner) this.findViewById(R.id.fld_action_veiculo);
		acaoVeicSubstField = (Spinner) this.findViewById(R.id.fld_action_veiculo_sub);
		
		String value = prefs.getString(ScaleConstants.DEFAULT_ACAO_ESCALADO_LABEL_PREF_ID, "");
		if(!value.equals("")){
			for(int i=0;i<acaoMotorEscalField.getCount();i++){
				if(value.equals(acaoMotorEscalField.getItemAtPosition(i).toString())){
					acaoMotorEscalField.setSelection(i);
					acaoCobrEscalField.setSelection(i);
					acaoVeicEscalField.setSelection(i);
					break;
				}
			}
		}
		
		value = prefs.getString(ScaleConstants.DEFAULT_ACAO_SUBST_LABEL_PREF_ID, "");
		if(!value.equals("")){
			for(int i=0;i<acaoMotorSubstField.getCount();i++){
				if(value.equals(acaoMotorSubstField.getItemAtPosition(i).toString())){
					acaoMotorSubstField.setSelection(i);
					acaoCobrSubstField.setSelection(i);
					acaoVeicSubstField.setSelection(i);
					break;
				}
			}
		}
		
		this.populateCombos();
		
		//Datetime Picker Begin
		horInicioField.setOnClickListener(new View.OnClickListener() {
			public void onClick(View v) {
				currentView = v;
				showDialog(BEGIN_TIME_DIALOG_ID);
			}
		});
		
		//Datetime Picker End
		horFinalField.setOnClickListener(new View.OnClickListener() {
			public void onClick(View v) {
				currentView = v;
				showDialog(END_TIME_DIALOG_ID);
			}
		});
		
		//Motorista search
		motorSubstField.setOnClickListener(new View.OnClickListener() {
			public void onClick(View v) {
				currentView = v;
				getMotoristaCobradorVeiculo(ScaleConstants.MOTORISTA_SEARCH_ID);
			}
		});
		
		//Cobrador search
		cobrSubstField.setOnClickListener(new View.OnClickListener() {
			public void onClick(View v) {
				currentView = v;
				getMotoristaCobradorVeiculo(ScaleConstants.COBRADOR_SEARCH_ID);
			}
		});
		
		//Veiculo search
		searchVeiculoBt.setOnClickListener(new OnClickListener() {
				
			@Override
			public void onClick(View v) {
				getMotoristaCobradorVeiculo(ScaleConstants.VEICULO_SEARCH_ID);
			}
		 });
		
		//Save option
		saveBt.setOnClickListener(new OnClickListener() {
				
			@Override
			public void onClick(View v) {
				if(horInicioEscalado.contains(horInicioField.getText().toString()) 
						&& horFinalEscalado.contains(horFinalField.getText().toString()) 
						&& codMotorSubst.equals("") 
						&& codCobrSubst.equals("") 
						&& codVeicSubstField.getText().toString().trim().equals("")) {  
					callGravaReal();
				} else {  
					setExitReplacement();  
				}  
			}
		 });
		
		//Cancel option
		cancelBt.setOnClickListener(new OnClickListener() {
				
			@Override
			public void onClick(View v) {
				setResult(RESULT_CANCELED);
				finish();
			}
		});
	}
	
	/**
	 * <p>
	 * Populates all combo fields 
	 * </p>
	 */
	private void populateCombos() {
		progressDialog = ProgressDialog.show(ExitScaleActivity.this,
				getString(R.string.msg_waiting), getString(R.string.msg_load_data), true, true);
		Thread thread = new Thread("Background2") {
			public void run() {
				/* popula motivos */
				Vector<HashMap<String, Object>> dataVec = null;
				try{
					dataVec = CallWSWrapper.getMotivos(ExitScaleActivity.this);
				} catch (Throwable e) {
					handler.sendEmptyMessage(100);
				}
				
				Enumeration<HashMap<String, Object>> el = dataVec.elements();
				HashMap<String, Object> dataHash = null;
				ArrayAdapter<String> adapter = new ArrayAdapter<String>(ExitScaleActivity.this, android.R.layout.simple_spinner_item);
				adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
				
				while(el.hasMoreElements()){
					dataHash = el.nextElement();
					//Log.d("TrueMobile", "motivo: " + dataHash.get(ScaleConstants.NOME_FLD).toString());
					adapter.add(dataHash.get(ScaleConstants.NOME_FLD).toString());
					motivosHash.put(dataHash.get(ScaleConstants.NOME_FLD).toString(),
							        dataHash.get(ScaleConstants.CODIGO_FLD).toString());
					
				}
				
				Message msg = new Message();
				msg.what = 200;
				msg.obj = adapter;
				handler.sendMessage(msg);
				
				
				/* popula locais */
				try{
					dataVec = CallWSWrapper.getLocais(ExitScaleActivity.this);
				} catch (Throwable e) {
					handler.sendEmptyMessage(100);
				}
				el = dataVec.elements();
				dataHash = null;
				adapter = new ArrayAdapter<String>(ExitScaleActivity.this, android.R.layout.simple_spinner_item);
				adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
				
				while(el.hasMoreElements()){
					dataHash = el.nextElement();
					adapter.add(dataHash.get(ScaleConstants.NOME_FLD).toString());
					locaisHash.put(dataHash.get(ScaleConstants.NOME_FLD).toString(),
							        dataHash.get(ScaleConstants.CODIGO_FLD).toString());
					
				}
				
				msg = new Message();
				msg.what = 300;
				msg.obj = adapter;
				handler.sendMessage(msg);
				
				/* popula tipos ocorrencias */
				try{
					dataVec = CallWSWrapper.getTipoOcorrencias(ExitScaleActivity.this);
				} catch (Throwable e) {
					handler.sendEmptyMessage(100);
				}
				el = dataVec.elements();
				dataHash = null;
				adapter = new ArrayAdapter<String>(ExitScaleActivity.this, android.R.layout.simple_spinner_item);
				adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
				
				
				tipoOccorrenciaHash.put(ScaleConstants.TIPO_OCORRENCIA_NENHUMA, "");
				adapter.add(ScaleConstants.TIPO_OCORRENCIA_NENHUMA);
				
				while(el.hasMoreElements()){
					dataHash = el.nextElement();
					adapter.add(dataHash.get(ScaleConstants.NOME_FLD).toString());
					tipoOccorrenciaHash.put(dataHash.get(ScaleConstants.NOME_FLD).toString(),
							        dataHash.get(ScaleConstants.CODIGO_FLD).toString());
					
				}
				
				msg = new Message();
				msg.what = 400;
				msg.obj = adapter;
				handler.sendMessage(msg);
				
				// get scale data
				scaleData = CallWSWrapper.getSaidas(ExitScaleActivity.this);
				
				progressDialog.dismiss();
			}
		};
		
		thread.start();
	}
	
	/**
	 * <p>
	 *  Sets an exit replacement 
	 * </p>
	 */
	private void setExitReplacement(){
		
		// set parameters
		try{
			
			this.checkNFullfillVeiculoFields();
			
			HashMap<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("DataEscala", currentDate); //data atual formato dd/mm/yyyy
			parameters.put("EscalaMatriz", escalaMatriz); //tabela emt_codigo
			parameters.put("CodigoGaragem", this.getString(R.string.garagem)); //preferencias "garage"
			parameters.put("CodigoTabelaEscalado", codTabelaEscalado); //grid tabela --> TBL_CODIGO_ESCALADO
			parameters.put("CodigoLinhaEscalado", codLinhaEscalado); //grid linha --> LIN_ESCALADO
			parameters.put("SequencialEscalado", codSeqEscalado); // grid pegada -->SEQUENCIAL_ESCALADO
			parameters.put("VeiculoEscalado", CallWSWrapper.getIdVeiculoByCodigo(codVeicField.getText().toString(), this)); //grid veiculo --> VEI_CODIGO_ESCALADO
			parameters.put("MotoristaEscalado", codMotorEscalado); // grid motorista --> EPG_CODIGOMOT_ESCALADO
			parameters.put("CobradorEscalado", codCobrEscalado); // grid cobrador --> EPG_CODIGOCOB_ESCALADO
			parameters.put("HorarioInicioEscalado", horInicioEscalado); // grid previsao --> HORARIOINICIO_ESCALADO
			parameters.put("HorarioFinalEscalado", horFinalEscalado); // grid final --> HORARIOFINAL_ESCALADO
			parameters.put("CodigoTabelaSubstituto", codTabelaSubst); // chamar GetSaidas --> grid tabela --> TBL_CODIGO_ESCALADO
			parameters.put("CodigoLinhaSubstituto", codLinhaSubst); // chamar GetSaidas --> grid linha --> LIN_ESCALADO
			parameters.put("SequencialSubstituto", codSeqSubst); // chamar GetSaidas --> grid pegada -->SEQUENCIAL_ESCALADO
			parameters.put("VeiculoSubstituto", codVeicSubstField.getText().toString().trim().equals("") ? CallWSWrapper.getIdVeiculoByCodigo(codVeicField.getText().toString(), this) : CallWSWrapper.getIdVeiculoByCodigo(codVeicSubstField.getText().toString(), this)); // chamar GetSaidas --> veiculo --> VEI_CODIGO_ESCALADO
			parameters.put("MotoristaSubstituto", codMotorSubst.equals("") ? codMotorEscalado : codMotorSubst); // chamar GetListaEmpregadosAtivos param: Motorista --> grid --> CODIGO
			parameters.put("CobradorSubstituto", codCobrSubst.equals("") ? codCobrEscalado : codCobrSubst); // chamar GetListaEmpregadosAtivos param: Cobrador --> grid --> CODIGO
			parameters.put("HorarioInicioSubstituto", currentDate+"T"+horInicioField.getText().toString()+":00Z"); // setar data no formato exemplo: 2011-05-16T09:17:00Z
			parameters.put("HorarioFinalSubstituto", currentDate+"T"+horFinalField.getText().toString()+":00Z"); // setar data no formato exemplo: 2011-05-16T09:17:00Z
			parameters.put("TurnoSubstituto", turnoSubst); // chamar GetSaidas --> grid turno --> TURNO_ESCALADO
			parameters.put("ViagensPerdidas", viagensPerdField.getText().toString().equals("") ? "0" :  viagensPerdField.getText().toString()); // num qualquer, pode ser quebrado, indica quantidade de viagens perdidas por conta de imprevisto
			parameters.put("CodigoMotivo", motivosHash.get(motivosField.getSelectedItem().toString())); // chamar GetMotivos --> grid --> CODIGO
			parameters.put("CodigoLocal", locaisHash.get(locaisField.getSelectedItem().toString()));  // chamar GetLocais --> grid --> CODIGO
			parameters.put("AcaoEscalado", this.prefs.getString(ScaleConstants.DEFAULT_ACAO_ESCALADO_PREF_ID, "3")); //1-Manter, 2-Ajustar, 3-Substituir // TODO analisar
			parameters.put("AcaoSubstituto", this.prefs.getString(ScaleConstants.DEFAULT_ACAO_SUBST_PREF_ID, "3")); // 1-Manter, 2-Ajustar, 3-Excluir // TODO analisar
			parameters.put("LimiteHorasPausa", "2"); // horas para intervalos, colocar valor  2
			parameters.put("CodigoOcorrenciaMotorista", codMotorSubst.equals("") ? "" : tipoOccorrenciaHash.get(tpOcorMotorField.getSelectedItem().toString())); // chamar GetTipOcorrencias --> grid --> CODIGO
			parameters.put("DataInicialOcorrenciaMotorista", currentDate); //colocar data no formato dd/mm/yyyy (sugerir dia da data de escala) 
			parameters.put("DataFinalOcorrenciaMotorista", currentDate); //colocar data no formato dd/mm/yyyy (sugerir dia da data de escala)
			parameters.put("ValorOcorrenciaMotorista", "0"); // preencher com valor 0
			parameters.put("CodigoOcorrenciaCobrador", codCobrSubst.equals("") ? "" : tipoOccorrenciaHash.get(tpOcorCobrField.getSelectedItem().toString())); // chamar GetTipOcorrencias --> grid --> CODIGO
			parameters.put("DataInicialOcorrenciaCobrador", currentDate); //colocar data no formato dd/mm/yyyy (sugerir dia da data de escala)  
			parameters.put("DataFinalOcorrenciaCobrador", currentDate); //colocar data no formato dd/mm/yyyy (sugerir dia da data de escala) 
			parameters.put("ValorOcorrenciaCobrador", "0"); // preencher com valor 0
			parameters.put("Observacoes", obsField.getText().toString().equals("") ? " " : obsField.getText().toString()); // colocar string vazia ou com alguma descrição
			parameters.put("Validar", prefs.getString(ScaleConstants.CHECK_REPLACEMENT_PREF, "true")); // obter de preferencias. valor booleano: true ou false
			parameters.put("IsMsSQL", "false"); // preencher com valor booleano false
			
			// Peform logs
			Log.d("TrueMobile", "DataEscala: " + currentDate); //data atual formato dd/mm/yyyy
			Log.d("TrueMobile", "EscalaMatriz: " + escalaMatriz); //tabela emt_codigo
			Log.d("TrueMobile", "CodigoGaragem: " + this.getString(R.string.garagem)); //preferencias "garage"
			Log.d("TrueMobile", "CodigoTabelaEscalado: " + codTabelaEscalado); //grid tabela --> TBL_CODIGO_ESCALADO
			Log.d("TrueMobile", "CodigoLinhaEscalado: " + codLinhaEscalado); //grid linha --> LIN_ESCALADO
			Log.d("TrueMobile", "SequencialEscalado: " + codSeqEscalado); // grid pegada -->SEQUENCIAL_ESCALADO
			Log.d("TrueMobile", "VeiculoEscalado: " + CallWSWrapper.getIdVeiculoByCodigo(codVeicField.getText().toString(), this)); //grid veiculo --> VEI_CODIGO_ESCALADO
			Log.d("TrueMobile", "MotoristaEscalado: " + codMotorEscalado); // grid motorista --> EPG_CODIGOMOT_ESCALADO
			Log.d("TrueMobile", "CobradorEscalado: " + codCobrEscalado); // grid cobrador --> EPG_CODIGOCOB_ESCALADO
			Log.d("TrueMobile", "HorarioInicioEscalado: " + horInicioEscalado); // grid previsao --> HORARIOINICIO_ESCALADO
			Log.d("TrueMobile", "HorarioFinalEscalado: " + horFinalEscalado); // grid final --> HORARIOFINAL_ESCALADO
			Log.d("TrueMobile", "CodigoTabelaSubstituto: " + codTabelaSubst); // chamar GetSaidas --> grid tabela --> TBL_CODIGO_ESCALADO
			Log.d("TrueMobile", "CodigoLinhaSubstituto: " + codLinhaSubst); // chamar GetSaidas --> grid linha --> LIN_ESCALADO
			Log.d("TrueMobile", "SequencialSubstituto: " + codSeqSubst); // chamar GetSaidas --> grid pegada -->SEQUENCIAL_ESCALADO
			Log.d("TrueMobile", "VeiculoSubstituto: " + (codVeicSubstField.getText().toString().trim().equals("") ? CallWSWrapper.getIdVeiculoByCodigo(codVeicField.getText().toString(), this) : CallWSWrapper.getIdVeiculoByCodigo(codVeicSubstField.getText().toString(), this))); // chamar GetSaidas --> veiculo --> VEI_CODIGO_ESCALADO
			Log.d("TrueMobile", "MotoristaSubstituto: " + (codMotorSubst.equals("") ? codMotorEscalado : codMotorSubst)); // chamar GetListaEmpregadosAtivos param: Motorista --> grid --> CODIGO
			Log.d("TrueMobile", "CobradorSubstituto: " + (codCobrSubst.equals("") ? codCobrEscalado : codCobrSubst)); // chamar GetListaEmpregadosAtivos param: Cobrador --> grid --> CODIGO
			Log.d("TrueMobile", "HorarioInicioSubstituto: " + currentDate+"T"+horInicioField.getText().toString()+":00Z"); // setar data no formato exemplo: 2011-05-16T09:17:00Z
			Log.d("TrueMobile", "HorarioFinalSubstituto: " + currentDate+"T"+horFinalField.getText().toString()+":00Z"); // setar data no formato exemplo: 2011-05-16T09:17:00Z
			Log.d("TrueMobile", "TurnoSubstituto: " + turnoSubst); // chamar GetSaidas --> grid turno --> TURNO_ESCALADO
			Log.d("TrueMobile", "ViagensPerdidas: " + (viagensPerdField.getText().toString().equals("") ? "0" :  viagensPerdField.getText().toString())); // num qualquer, pode ser quebrado, indica quantidade de viagens perdidas por conta de imprevisto
			Log.d("TrueMobile", "CodigoMotivo: " +  motivosHash.get(motivosField.getSelectedItem().toString())); // chamar GetMotivos --> grid --> CODIGO
			Log.d("TrueMobile", "CodigoLocal: " + locaisHash.get(locaisField.getSelectedItem().toString()));  // chamar GetLocais --> grid --> CODIGO
			Log.d("TrueMobile", "AcaoEscalado: " + this.prefs.getString(ScaleConstants.DEFAULT_ACAO_ESCALADO_PREF_ID, "3")); //1-Manter, 2-Ajustar, 3-Substituir // TODO analisar
			Log.d("TrueMobile", "AcaoSubstituto: " + this.prefs.getString(ScaleConstants.DEFAULT_ACAO_SUBST_PREF_ID, "3")); // 1-Manter, 2-Ajustar, 3-Excluir // TODO analisar
			Log.d("TrueMobile", "LimiteHorasPausa: " + "2"); // horas para intervalos, colocar valor  2
			Log.d("TrueMobile", "CodigoOcorrenciaMotorista: " + (codMotorSubst.equals("") ? "" : tipoOccorrenciaHash.get(tpOcorMotorField.getSelectedItem().toString()))); // chamar GetTipOcorrencias --> grid --> CODIGO
			Log.d("TrueMobile", "DataInicialOcorrenciaMotorista: " + currentDate); //colocar data no formato dd/mm/yyyy (sugerir dia da data de escala) 
			Log.d("TrueMobile", "DataFinalOcorrenciaMotorista: " + currentDate); //colocar data no formato dd/mm/yyyy (sugerir dia da data de escala)
			Log.d("TrueMobile", "ValorOcorrenciaMotorista: " + "0"); // preencher com valor 0
			Log.d("TrueMobile", "CodigoOcorrenciaCobrador: " + (codCobrSubst.equals("") ? "" : tipoOccorrenciaHash.get(tpOcorCobrField.getSelectedItem().toString()))); // chamar GetTipOcorrencias --> grid --> CODIGO
			Log.d("TrueMobile", "DataInicialOcorrenciaCobrador: " + currentDate); //colocar data no formato dd/mm/yyyy (sugerir dia da data de escala)  
			Log.d("TrueMobile", "DataFinalOcorrenciaCobrador: " + currentDate); //colocar data no formato dd/mm/yyyy (sugerir dia da data de escala) 
			Log.d("TrueMobile", "ValorOcorrenciaCobrador: " + "0"); // preencher com valor 0
			Log.d("TrueMobile", "Observacoes: " + (obsField.getText().toString().equals("") ? " " : obsField.getText().toString())); // colocar string vazia ou com alguma descrição
			Log.d("TrueMobile", "Validar: " + prefs.getString(ScaleConstants.CHECK_REPLACEMENT_PREF, "true")); // obter de preferencias. valor booleano: true ou false
			Log.d("TrueMobile", "IsMsSQL: " + "false"); // preencher com valor booleano false
			
			// connect to the ws
			
			String result = Connection.getSetData("EnviarSubstituacao", "http://tempuri.org/EnviarSubstituacao", parameters, this);
			Log.d("TrueMobile", "setExitReplacement OK: " + result);
			if(result.equalsIgnoreCase("OK")){
				Treatment.toastMessage(this, getString(R.string.msg_ok_exit_Scale));
				setResult(RESULT_OK);
				finish();
			} else {
				Treatment.toastMessage(this, getString(R.string.msg_incomplete_exit_Scale) + result);
			}
		} catch (Throwable e) {
			Log.d("TrueMobile", "setExitReplacement erro: " + e.toString());
			Treatment.toastMessage(this, getString(R.string.msg_error_exit_Scale) + e);
		}
	}
	
	/**
 	 * <p>
	 * Call the web service grava real method, used when the exit scaled is confirmed 
	 * </p>
	 * 
	 * @return - Return string indicating the operation status
	 */
	private String callGravaReal(){
		HashMap<String, Object> parameters = new HashMap<String, Object>(); 
		
		parameters.put("HorarioInicioReal", horInicioEscalado);
		parameters.put("VeiculoIdReal", CallWSWrapper.getIdVeiculoByCodigo(codVeicField.getText().toString(), this));
		parameters.put("CodigoMotoristaReal", codMotorEscalado);
		parameters.put("CodigoCobradorReal", codCobrEscalado);
		parameters.put("Observacoes", " ");
		parameters.put("EscalaMatriz", escalaMatriz);
		parameters.put("Tabela", codTabelaEscalado);
		parameters.put("Sequencial", codSeqEscalado);
		
		Log.d("TrueMobile", "HorarioInicioReal: " + horInicioEscalado);
		Log.d("TrueMobile", "VeiculoIdReal: " + CallWSWrapper.getIdVeiculoByCodigo(codVeicField.getText().toString(), this));
		Log.d("TrueMobile", "CodigoMotoristaReal: " + codMotorEscalado);
		Log.d("TrueMobile", "CodigoCobradorReal: " + codCobrEscalado);
		Log.d("TrueMobile", "Observacoes: " + " ");
		Log.d("TrueMobile", "EscalaMatriz: " + escalaMatriz);
		Log.d("TrueMobile", "Tabela: " + codTabelaEscalado);
		Log.d("TrueMobile", "Sequencial: " + codSeqEscalado);
		
		String result = "";
		
		try {
			result = Connection.getSetData("GravaReal", "http://tempuri.org/GravaReal", parameters, this);
			Log.d("TrueMobile", "GravaReal status: " + result);
			if(result.equalsIgnoreCase("OK")){
				Treatment.toastMessage(this, getString(R.string.msg_ok_exit_Scale));
				setResult(RESULT_OK);
				finish();
			} else {
				Treatment.toastMessage(this, getString(R.string.msg_incomplete_exit_Scale) + result);
			}
		} catch (Throwable e) {
			Log.d("TrueMobile", "setExitReplacement erro: " + e.toString());
			Treatment.toastMessage(this, getString(R.string.msg_error_exit_Scale) + e);
		}
		
		return result;
	}
	
	/**
	 * <p>
	 * Get motorista, cobrador or veiculo information necessary for settting the exit replacement parameters
	 * </p>
	 * 
	 * @return - Vector with motorista, cobrador or veiculo informations
	 */
	private void getMotoristaCobradorVeiculo(final byte searchType) {
		
		String msg = "";
		if(searchType == ScaleConstants.MOTORISTA_SEARCH_ID){
			msg = getString(R.string.msg_load_data_driver);
		} else if(searchType == ScaleConstants.COBRADOR_SEARCH_ID){
			msg = getString(R.string.msg_load_data_collector);
		} else if(searchType == ScaleConstants.VEICULO_SEARCH_ID){
			msg = getString(R.string.msg_load_data_vehicle);
		}
		
		
		
		progressDialog.dismiss();
		progressDialog = null;
		System.gc();
		
		progressDialog = ProgressDialog.show(ExitScaleActivity.this,
				getString(R.string.msg_waiting), msg, true, true);
		progressDialog.setOnCancelListener(new OnCancelListener() {
			
			@Override
			public void onCancel(DialogInterface dialog) {
				loadCancelled = true;
			}
		});
		
		Thread thread = new Thread("Background2") {
			public void run() {
				
				if(!loadCancelled){
					if(searchType == ScaleConstants.MOTORISTA_SEARCH_ID){
						currentSearchType = ScaleConstants.MOTORISTA_SEARCH_ID;
						showDialog(MOTORISTA_DIALOG_ID);
					} else if(searchType == ScaleConstants.COBRADOR_SEARCH_ID){
						currentSearchType = ScaleConstants.COBRADOR_SEARCH_ID;
						showDialog(COBRADOR_DIALOG_ID);
					} else if(searchType == ScaleConstants.VEICULO_SEARCH_ID){
						currentSearchType = ScaleConstants.VEICULO_SEARCH_ID;
						showDialog(VEICULO_DIALOG_ID);
					}
				} else {
					loadCancelled = false;
				}
			}
		};
		
		handler.postDelayed(thread, 2000);
	}
	
	/**
	 * <p>
	 * 	Time Picker listener
	 * </p>
	 */
	private TimePickerDialog.OnTimeSetListener mTimeSetListener =
		new TimePickerDialog.OnTimeSetListener() {
		public void onTimeSet(TimePicker view, int hour, int minute) {
			String hourStr;
			String minStr;
			hourStr = String.valueOf(hour);
			minStr = String.valueOf(minute);
			if(hourStr.length() == 1){
				hourStr = "0" + hour;
			}
			
			if(minStr.length() == 1){
				minStr = "0" + minute;
			}
			
			((EditText)currentView).setText(hourStr+":"+minStr);
		}
	};
	
	/**
	 * <p>
	 * 	Create a bundled dialog
	 * </p>
	 */
	protected Dialog onCreateDialog(int id) {
		switch (id) {
			case BEGIN_TIME_DIALOG_ID:
				currentDialogID = BEGIN_TIME_DIALOG_ID;
				
				//format hour and minute to begin time dialog
				int beginHour = Integer.parseInt((horInicioField.getText().toString()).substring(0, 2));
				int beginMinute = Integer.parseInt((horInicioField.getText().toString()).substring(3, 5));
				currentDialog = new TimePickerDialog(this, mTimeSetListener, beginHour, beginMinute, true);
				break;
			case END_TIME_DIALOG_ID:
				currentDialogID = END_TIME_DIALOG_ID;
				
				//format hour and minute to end time dialog
				int endHour = Integer.parseInt((horFinalField.getText().toString()).substring(0, 2));
				int endMinute = Integer.parseInt((horFinalField.getText().toString()).substring(3, 5));
				currentDialog = new TimePickerDialog(this, mTimeSetListener, endHour, endMinute, true);
				break;
			case MOTORISTA_DIALOG_ID:
				currentDialogID = MOTORISTA_DIALOG_ID;
				
		        tableViewVec.removeAllElements();
		        currentDialog = new Dialog(ExitScaleActivity.this);
		        currentDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
	  		    LayoutInflater inflater = LayoutInflater.from(ExitScaleActivity.this);
	  		    View layout = inflater.inflate(R.layout.search_driver_dialog,
	  					(ViewGroup) currentDialog.findViewById(R.id.layout_root));
	  		    currentDialog.setTitle(getString(R.string.search_driver));
	  		    currentDialog.setContentView(layout);
	  		   
	  		    /* creates the pagination for motorista */
			    paginator = new Paginator(this.filterMotorista(scaleData), this.pageSize);
		    
		        //Vector<HashMap<String, Object>> result = (Vector<HashMap<String, Object>>) args.getSerializable(ScaleConstants.PARAMETROS);
		        this.loadPage(this.paginator.getFirstPage());
				
				progressDialog.dismiss();
				break;
			case COBRADOR_DIALOG_ID:
				currentDialogID = COBRADOR_DIALOG_ID;
				
                tableViewVec.removeAllElements();
                currentDialog = new Dialog(ExitScaleActivity.this);
                currentDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
  		  	    inflater = LayoutInflater.from(ExitScaleActivity.this);
  			    layout = inflater.inflate(R.layout.search_collector_dialog,
  				  	   (ViewGroup) currentDialog.findViewById(R.id.layout_root));
  			    currentDialog.setTitle(getString(R.string.search_collector));
  			    currentDialog.setContentView(layout);
  			  
  			    /* creates the pagination for motorista */
			    paginator = new Paginator(this.filterCobrador(scaleData), 10);
    
                //result = (Vector<HashMap<String, Object>>) args.getSerializable(ScaleConstants.PARAMETROS);
                this.loadPage(this.paginator.getFirstPage());
              
		        progressDialog.dismiss();
		        break;
			case VEICULO_DIALOG_ID:
				currentDialogID = VEICULO_DIALOG_ID;
				
                tableViewVec.removeAllElements();
                
                currentDialog = new Dialog(ExitScaleActivity.this);
                currentDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
  			    inflater = LayoutInflater.from(ExitScaleActivity.this);
  			    layout = inflater.inflate(R.layout.search_vehicle_dialog,
  				   	  (ViewGroup) currentDialog.findViewById(R.id.layout_root));
  			    currentDialog.setTitle(getString(R.string.search_vehicle));
  			    currentDialog.setContentView(layout);
  			  
  			    /* creates the pagination for motorista */
			    paginator = new Paginator(this.filterVeiculo(scaleData), 10);
    
                //result = (Vector<HashMap<String, Object>>) args.getSerializable(ScaleConstants.PARAMETROS);
                this.loadPage(this.paginator.getFirstPage());
       
                progressDialog.dismiss();
    
		        break;
		}
		
		if(currentDialogID == MOTORISTA_DIALOG_ID 
				|| currentDialogID == COBRADOR_DIALOG_ID 
				|| currentDialogID == VEICULO_DIALOG_ID) {
			/* setup dialog's pagination and search buttons */
			resultsLbl = (TextView) currentDialog.findViewById(R.id.results);
			previoustBt = (Button) currentDialog.findViewById(R.id.btn_previous);
			nextBt = (Button) currentDialog.findViewById(R.id.btn_next);
			firstPageBt = (Button) currentDialog.findViewById(R.id.btn_first_page);
			lastPagetBt = (Button) currentDialog.findViewById(R.id.btn_last_page);
			firstPageBt.setEnabled(false);
			lastPagetBt.setEnabled(false);
			firstPageBt.setTextColor(Color.rgb(49, 48, 49));
			lastPagetBt.setTextColor(Color.rgb(49, 48, 49));
			
			previoustBt.setOnClickListener(new OnClickListener() {
				 
				 @Override
				 public void onClick(View v) {
					getPreviousPage();
					refreshPaginationButtons();
				 }
			});
			 
			nextBt.setOnClickListener(new OnClickListener() {
				 
				 @Override
				 public void onClick(View v) {
					getNextPage();
					refreshPaginationButtons();
				 }
			 });
			
			firstPageBt.setOnClickListener(new OnClickListener() {
				 
				 @Override
				 public void onClick(View v) {
					loadFirstPage();
					refreshPaginationButtons();
				 }
			});
			 
			lastPagetBt.setOnClickListener(new OnClickListener() {
				 
				 @Override
				 public void onClick(View v) {
					loadLastPage();
					refreshPaginationButtons();
				 }
			 });
			
			
			
			search = (EditText) currentDialog.findViewById(R.id.search);
	 		  
			/* defines action for dialog's search button */
			searchBt = (Button) currentDialog.findViewById(R.id.btn_search);
			searchBt.setOnClickListener(new OnClickListener() {
				
			   @Override
			   public void onClick(View v) {
					filterDataBySearch(search.getText().toString().trim());
			   }
			});
			
			/* refreshes pagitnation's labels and buttons */
			if(currentDialogID == MOTORISTA_DIALOG_ID
			   || currentDialogID == COBRADOR_DIALOG_ID 
			   || currentDialogID == VEICULO_DIALOG_ID){
				refreshPaginationButtons();
			}
			
			// force garbage collection
			System.gc();
			
			currentDialog.setOnCancelListener(new OnCancelListener() {
				
				@Override
				public void onCancel(DialogInterface dialog) {
					if(progressDialog != null){
						progressDialog.dismiss();
					}
				}
			});
			
			/* checks if the loading of the dialogs was cancelled */
			if(loadCancelled){
				return null;
			} else {
				loadCancelled = false;
			}
		}
		
		return currentDialog;
	}
	
	/**
	 * <p>
	 * Searches the dialog's data by given a specifed search filter and refreshes pagination data
	 * </p>
	 * 
	 * @param filter - Search filering
	 */
	private void filterDataBySearch(String filter){
		 Vector<HashMap<String, Object>> result = new Vector<HashMap<String, Object>>();
		  
		 if(currentDialogID == MOTORISTA_DIALOG_ID){ 
			 for (Iterator<HashMap<String, Object>> iterator = scaleData.iterator(); iterator.hasNext();) {
		    	   HashMap<String, Object> map = iterator.next();
		    	  
		    	   if(map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO) != null && map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase()) 
		    			   || map.get(ScaleConstants.EPG_NOMEMOT_ESCALADO) != null && map.get(ScaleConstants.EPG_NOMEMOT_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase())){
			    	   result.add(map);
			       }
			  }
			 
			 /* refreshes the pagination data for motorista */
			 paginator = new Paginator(this.filterMotorista(result), this.pageSize);
		     this.loadPage(this.paginator.getFirstPage());
		     
		 } else if(currentDialogID == COBRADOR_DIALOG_ID){ 
			 for (Iterator<HashMap<String, Object>> iterator = scaleData.iterator(); iterator.hasNext();) {
		    	   HashMap<String, Object> map = iterator.next();
		    	  
		    	   if(map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO) != null && map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase()) 
		    			   || map.get(ScaleConstants.EPG_NOMECOB_ESCALADO) != null && map.get(ScaleConstants.EPG_NOMECOB_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase())){
			    	   result.add(map);
			       }
			  }
			 
			 /* refreshes the pagination data for cobrador */
			 paginator = new Paginator(this.filterCobrador(result), this.pageSize);
		     this.loadPage(this.paginator.getFirstPage());
		     
		 } else if(currentDialogID == VEICULO_DIALOG_ID){ 
			 for (Iterator<HashMap<String, Object>> iterator = scaleData.iterator(); iterator.hasNext();) {
		    	   HashMap<String, Object> map = iterator.next();
		    	  
		    	   if(map.get(ScaleConstants.VEI_CODIGO_ESCALADO) != null && map.get(ScaleConstants.VEI_CODIGO_ESCALADO).toString().toLowerCase().contains(filter.toLowerCase())){
			    	   result.add(map);
			       }
			  }
			 
			 /* refreshes the pagination data for veiculo */
			 paginator = new Paginator(this.filterVeiculo(result), this.pageSize);
		     this.loadPage(this.paginator.getFirstPage());
		 }
		 
		 refreshPaginationButtons();
	}
	
	/**
	 * <p>
	 * Filters the motorista data, excluding all data which is related to the already scaled motorista
	 * </p>
	 * 
	 * @return - Filtered motorista data
	 */
	private Vector<HashMap<String, Object>> filterMotorista(Vector<HashMap<String, Object>> data){
		  Vector<HashMap<String, Object>> result = new Vector<HashMap<String, Object>>();
		  
		  if(data != null){
			  for (Iterator<HashMap<String, Object>> iterator = data.iterator(); iterator.hasNext();) {
		    	   HashMap<String, Object> map = iterator.next();
		    	 	   
				   /* check if the motorista substituto is the same as escalado */
			       if(map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO) != null 
			    		   && (!map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO).toString().equals(codMotorEscalado))){
			    	   result.add(map);
			       }
			  }
		  }
		  
		  return result;
	}
	
	/**
	 * <p>
	 * Filters the cobrador data, excluding all data which is related to the already scaled cobrador
	 * </p>
	 * 
	 * @return - Filtered cobrador data
	 */
	private Vector<HashMap<String, Object>> filterCobrador(Vector<HashMap<String, Object>> data){
		  Vector<HashMap<String, Object>> result = new Vector<HashMap<String, Object>>();
		  
		  if(data != null){
			  for (Iterator<HashMap<String, Object>> iterator = data.iterator(); iterator.hasNext();) {
		    	   HashMap<String, Object> map = iterator.next();
		    	 	   
		    	   /* check if the cobrador substituto is the same as escalado */
			       if(map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO) != null 
			        		 && !(map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO).toString().equals(codCobrEscalado))){
			    	   result.add(map);
			       }
			  }
		  }
		  
		  return result;
	}
	
	/**
	 * <p>
	 * Filters the veiculo data, excluding all data which is related to the already scaled veiculo
	 * </p>
	 * 
	 * @return - Filtered veiculo data
	 */
	private Vector<HashMap<String, Object>> filterVeiculo(Vector<HashMap<String, Object>> data){
		  Vector<HashMap<String, Object>> result = new Vector<HashMap<String, Object>>();
		  
		  if(data != null){
			  for (Iterator<HashMap<String, Object>> iterator = data.iterator(); iterator.hasNext();) {
		    	   HashMap<String, Object> map = iterator.next();
		    	 	   
		    	   /* check if the veiculo substituto is the same as escalado */
			       if(map.get(ScaleConstants.VEI_CODIGO_ESCALADO) != null 
			        		 && !(map.get(ScaleConstants.VEI_CODIGO_ESCALADO).toString().equals(codVeicField.getText().toString()))){
			    	   result.add(map);
			       }
			  }
		  }
		  
		  return result;
	}
	
    private OnClickListener onClickListener = new OnClickListener() {
			
		@Override
		public void onClick(View v) {
			resetTableSelection();
			v.setBackgroundColor(Color.rgb(15, 15, 15));
	        tableViewVec.add(v);
		}
	};
	
    private OnLongClickListener onLongClickListener = new OnLongClickListener() {
	
		@Override
		public boolean onLongClick(View v) {
			resetTableSelection();
			v.setBackgroundColor(Color.rgb(15, 15, 15));
	        tableViewVec.add(v);
			setCobradorMotoristaVeiculo((TableRow)v);
			return true;
		}
	};
		
	/**
	 * <p>
	 * Adds table row's view for displaying it's content
	 * </p>
	 * 
	 * @param row - Table row
	 * @param obj - Table row content 
	 */
	private void addViewRow(TableRow row, Object obj, Context ctx) {
		if (obj != null) {
			TextView view = new TextView(ctx);
			view.setText(obj.toString());
			row.addView(view);
			row.setOnClickListener(onClickListener);
			row.setOnLongClickListener(onLongClickListener);
		} else {
			TextView view = new TextView(this);
			view.setText("");
			row.addView(view);
			row.setOnClickListener(onClickListener);
			row.setOnLongClickListener(onLongClickListener);
		}
	}
	
	/**
	 * </p>
	 *  Resets table selection
	 * </p>
	 */
	private void resetTableSelection(){
		Enumeration<View> tableViewEnum = tableViewVec.elements();
		while(tableViewEnum.hasMoreElements()){
			View v = tableViewEnum.nextElement();
			v.setBackgroundColor(v.getDrawingCacheBackgroundColor());
			tableViewVec.remove(v);
		}
	}
	
	/**
	 * <p>
	 * Sets values for motorista, cobrador e veiculos substitutos
	 * </p>
	 */
	private void setCobradorMotoristaVeiculo(TableRow row){
		if(currentSearchType == ScaleConstants.MOTORISTA_SEARCH_ID){
			codMotorSubst = ((TextView)row.getChildAt(1)).getText().toString();
			motorSubstField.setText(((TextView)row.getChildAt(2)).getText().toString());
			codTabelaSubst = ((TextView)row.getChildAt(3)).getText().toString();
			codLinhaSubst = ((TextView)row.getChildAt(4)).getText().toString();
			codSeqSubst = ((TextView)row.getChildAt(5)).getText().toString();
			turnoSubst =  ((TextView)row.getChildAt(6)).getText().toString();
			
		    removeDialog(MOTORISTA_DIALOG_ID);
		} else if(currentSearchType == ScaleConstants.COBRADOR_SEARCH_ID){
			codCobrSubst = ((TextView)row.getChildAt(1)).getText().toString();
			cobrSubstField.setText(((TextView)row.getChildAt(2)).getText().toString());
			codTabelaSubst = ((TextView)row.getChildAt(3)).getText().toString();
			codLinhaSubst = ((TextView)row.getChildAt(4)).getText().toString();
			codSeqSubst = ((TextView)row.getChildAt(5)).getText().toString();
			turnoSubst = ((TextView)row.getChildAt(6)).getText().toString();
			
		    removeDialog(COBRADOR_DIALOG_ID);
		} if(currentSearchType == ScaleConstants.VEICULO_SEARCH_ID){
			codVeicSubstField.setText(((TextView)row.getChildAt(1)).getText().toString());
			codTabelaSubst = ((TextView)row.getChildAt(2)).getText().toString();
			codLinhaSubst = ((TextView)row.getChildAt(3)).getText().toString();
			codSeqSubst = ((TextView)row.getChildAt(4)).getText().toString();
			turnoSubst = ((TextView)row.getChildAt(5)).getText().toString();
			
		    removeDialog(VEICULO_DIALOG_ID);
		}
	}
	
	/**
 	 * <p>
	 *  Check and full fill the necessary field if the veiculo code was put manually
	 * </p>
	 */
	private void checkNFullfillVeiculoFields(){
		
		if((codTabelaSubst.equals("") || codLinhaSubst.equals("") || codSeqSubst.equals("") || turnoSubst.equals(""))){
			
			 for (Iterator<HashMap<String, Object>> iterator = scaleData.iterator(); iterator.hasNext();) {
		    	   HashMap<String, Object> map = iterator.next();
		    	   if(map.get(ScaleConstants.VEI_CODIGO_ESCALADO) != null 
			        		 && !(map.get(ScaleConstants.VEI_CODIGO_ESCALADO).toString().equals(codVeicSubstField.getText().toString().trim()))){
		    		   
		    			codTabelaSubst = map.get(ScaleConstants.TBL_CODIGO_ESCALADO).toString();
			   			codLinhaSubst = map.get(ScaleConstants.LIN_ESCALADO).toString();
			   			codSeqSubst = map.get(ScaleConstants.SEQUENCIAL_ESCALADO).toString();
			   			turnoSubst = map.get(ScaleConstants.TURNO_ESCALADO).toString();
			   			break;
			       }
			 }
		}
	}
	
	/**
	 * <p>
	 * Updates the dialog pagination's buttons and labels
	 * </p>
	 */
	public void refreshPaginationButtons(){
		if(hasNextPage()){
			nextBt.setEnabled(true);
			nextBt.setTextColor(Color.rgb(255, 177, 62));
			lastPagetBt.setEnabled(true);
			lastPagetBt.setTextColor(Color.rgb(255, 177, 62));
		} else {
			nextBt.setEnabled(false);
			nextBt.setTextColor(Color.rgb(49, 49, 49));
			lastPagetBt.setEnabled(false);
			lastPagetBt.setTextColor(Color.rgb(49, 49, 49));
		}
		
		if(hasPreviousPage()){
			previoustBt.setEnabled(true);
			previoustBt.setTextColor(Color.rgb(255, 177, 62));
			firstPageBt.setEnabled(true);
			firstPageBt.setTextColor(Color.rgb(255, 177, 62));
		} else {
			previoustBt.setEnabled(false);
			previoustBt.setTextColor(Color.rgb(49, 49, 49));
			firstPageBt.setEnabled(false);
			firstPageBt.setTextColor(Color.rgb(49, 49, 49));
		}
		
		int totalRecords = getTotalRecords();
		int pageSize =  getPageSize();
		int curPageIndex = getCurrentPageIndex();
		String interval = "";
		
		if(pageSize >= totalRecords){
			interval = String.valueOf(totalRecords);
		} else if (hasNextPage()){
			interval = String.valueOf((curPageIndex*pageSize)+1) + "-" + String.valueOf((curPageIndex+1)*pageSize);
		} else {
			interval = String.valueOf((curPageIndex*pageSize)+1) + "-" + String.valueOf(totalRecords);
		}
		
		if(totalRecords > 0){
			this.resultsLbl.setText(getString(R.string.label_show) + " " + interval + " " + getString(R.string.label_items) + " " + totalRecords + ".");
		} else {
			this.resultsLbl.setText(getString(R.string.no_results_page));
		}
	}
	
	/**
	 * <p>
	 * Loads a page in the table
	 * </p>
	 * 
	 * @param data - Table page's data
	 */
	protected void loadPage(Vector<HashMap<String, Object>> data){
		if(data != null){
		   TableLayout tableLayout = (TableLayout) currentDialog.findViewById(R.id.dynamic_header);
		   tableLayout.removeViews(1, tableLayout.getChildCount()-1);
		   boolean colorSwitch = false;
	       for (Iterator<HashMap<String, Object>> iterator = data.iterator(); iterator.hasNext();) {
	    	  HashMap<String, Object> map = iterator.next();
	    	 
		      TableRow row = new TableRow(currentDialog.getContext());
		      row.setGravity(Gravity.CENTER_VERTICAL);
			  row.setPadding(8, 0, 0, 0);
		      
		      if(!colorSwitch){
				   row.setBackgroundColor(Color.rgb(49, 48, 49));
				   row.setDrawingCacheBackgroundColor(Color.rgb(49, 48, 49));
				   
			   } else {
				   row.setBackgroundColor(Color.rgb(39, 39, 39));
				   row.setDrawingCacheBackgroundColor(Color.rgb(39, 39, 39));
			   }
			   
			   colorSwitch = !colorSwitch;
			   
			   if(currentDialogID == MOTORISTA_DIALOG_ID) {
				  Date dateHorarioInicioEscalado = DateFormatUtil.formatString2Date(map.get(ScaleConstants.HORARIOINICIO_ESCALADO).toString(),DateFormatUtil.FORMAT_CMIS_SQL);
			      String HorarioInicioEscalado = DateFormatUtil.formatDate2String(dateHorarioInicioEscalado,DateFormatUtil.FORMAT_TIME_DEFAULT);
			      
			      Date dateHorarioFinalEscalado = DateFormatUtil.formatString2Date(map.get(ScaleConstants.HORARIOFINAL_ESCALADO).toString(),DateFormatUtil.FORMAT_CMIS_SQL);
				  String horarioFinalEscalado = DateFormatUtil.formatDate2String(dateHorarioFinalEscalado,DateFormatUtil.FORMAT_TIME_DEFAULT);
			
			      addViewRow(row, HorarioInicioEscalado, currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.EPG_CODIGOMOT_ESCALADO),currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.EPG_NOMEMOT_ESCALADO),currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.TBL_CODIGO_ESCALADO),currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.LIN_ESCALADO),currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.SEQUENCIAL_ESCALADO),currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.TURNO_ESCALADO),currentDialog.getContext());
			      addViewRow(row, horarioFinalEscalado,currentDialog.getContext());
					
			   } else if(currentDialogID == COBRADOR_DIALOG_ID) {
				   
				  Date dateHorarioInicioEscalado = DateFormatUtil.formatString2Date(map.get(ScaleConstants.HORARIOINICIO_ESCALADO).toString(),DateFormatUtil.FORMAT_CMIS_SQL);
		          String horarioInicioEscalado = DateFormatUtil.formatDate2String(dateHorarioInicioEscalado,DateFormatUtil.FORMAT_TIME_DEFAULT);
		            
		          Date dateHorarioFinalEscalado = DateFormatUtil.formatString2Date(map.get(ScaleConstants.HORARIOFINAL_ESCALADO).toString(),DateFormatUtil.FORMAT_CMIS_SQL);
				  String horarioFinalEscalado = DateFormatUtil.formatDate2String(dateHorarioFinalEscalado,DateFormatUtil.FORMAT_TIME_DEFAULT);
		  
		          addViewRow(row, horarioInicioEscalado, currentDialog.getContext());
		          addViewRow(row, map.get(ScaleConstants.EPG_CODIGOCOB_ESCALADO),currentDialog.getContext());
		          addViewRow(row, map.get(ScaleConstants.EPG_NOMECOB_ESCALADO),currentDialog.getContext());
		          addViewRow(row, map.get(ScaleConstants.TBL_CODIGO_ESCALADO),currentDialog.getContext());
		          addViewRow(row, map.get(ScaleConstants.LIN_ESCALADO),currentDialog.getContext());
		          addViewRow(row, map.get(ScaleConstants.SEQUENCIAL_ESCALADO),currentDialog.getContext());
		          addViewRow(row, map.get(ScaleConstants.TURNO_ESCALADO),currentDialog.getContext());
		          addViewRow(row, horarioFinalEscalado,currentDialog.getContext());
					
			   } else if(currentDialogID == VEICULO_DIALOG_ID) {
				  Date dateHorarioInicioEscalado = DateFormatUtil.formatString2Date(map.get(ScaleConstants.HORARIOINICIO_ESCALADO).toString(),DateFormatUtil.FORMAT_CMIS_SQL);
			      String horarioInicioEscalado = DateFormatUtil.formatDate2String(dateHorarioInicioEscalado,DateFormatUtil.FORMAT_TIME_DEFAULT);
			         
			      Date dateHorarioFinalEscalado = DateFormatUtil.formatString2Date(map.get(ScaleConstants.HORARIOFINAL_ESCALADO).toString(),DateFormatUtil.FORMAT_CMIS_SQL);
				  String horarioFinalEscalado = DateFormatUtil.formatDate2String(dateHorarioFinalEscalado,DateFormatUtil.FORMAT_TIME_DEFAULT);
			  
			      addViewRow(row, horarioInicioEscalado, currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.VEI_CODIGO_ESCALADO),currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.TBL_CODIGO_ESCALADO),currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.LIN_ESCALADO),currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.SEQUENCIAL_ESCALADO),currentDialog.getContext());
			      addViewRow(row, map.get(ScaleConstants.TURNO_ESCALADO),currentDialog.getContext());
			      addViewRow(row, horarioFinalEscalado,currentDialog.getContext());	
			  }
			   
			  tableLayout.addView(row, new TableLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));
	      }
       }
	}
}