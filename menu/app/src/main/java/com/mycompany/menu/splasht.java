package com.mycompany.menu;

import android.os.*;
import android.app.*;
import android.content.*;
import android.widget.TextView.*;

public class splasht extends Activity{
	@Override
	protected void onCreate(Bundle SavedInstanceState){
		super.onCreate(SavedInstanceState);
		setContentView(R.layout.splashtx);
		getActionBar().hide();
		
		Handler h2=new Handler();
		h2.postDelayed(new Runnable(){
			@Override
			public void run() {
				finish();
				startActivity(new Intent(splasht.this,MainActivity.class));
			}
		},2000);
	}
}
