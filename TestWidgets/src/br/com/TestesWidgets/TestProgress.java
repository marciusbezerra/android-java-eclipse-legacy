package br.com.TestesWidgets;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;

public class TestProgress extends Activity implements Runnable {
	
	ProgressBar p;
	Button b;
	Thread t;
	Handler h;
	int i;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.test_progress);
		
		p = (ProgressBar) findViewById(R.id.progresso);
		b = (Button) findViewById(R.id.bt_progresso_download);
		
		b.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View v) {
				h = new Handler();
				t = new Thread(TestProgress.this);
				t.start();
			}
		});
	}

	@Override
	public void run() {
		i = 1;
		try {
			while (i <= 100) {
				Thread.sleep(100);
				h.post(new Runnable() {
					
					@Override
					public void run() {
						p.setProgress(i++);
					}
				});
			}
		}catch (Exception e){
			e.printStackTrace();
		}
	}
}
