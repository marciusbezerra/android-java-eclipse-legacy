package br.com.mcb.mcbserviceapplication;

import android.app.Application;
import android.content.Context;

public class MCBServiceApp extends Application {
	
    private static Context context;
    public static final String TAG = "MCBServiceApplication";

    @Override
    public void onCreate() {
        super.onCreate();
        context = getApplicationContext();
    }

    public static Context getContext() {
        return context;
    }
    
}
