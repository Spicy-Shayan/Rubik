package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.widget.Button;
import android.widget.TextView;
import android.view.View.*;
import android.view.*;
import android.content.Intent;
import android.content.*;
import android.widget.*;
import com.adivery.sdk.Adivery;
import android.util.*;

public class MainActivity extends Activity 
{
	public void onBackPressed(){
		Log.w("g","d");
	}
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
		toolbarj.tb(this,"آموزش حل مبتدی روبیک");
		
		SharedPreferences sp=getSharedPreferences("datas",MODE_PRIVATE);
		Boolean isfropb=sp.getBoolean("isfrop",true);
		if (isfropb){
			Log.w("h","f");
			startActivity(new Intent(MainActivity.this,settingj.class));
		}
		
		Adivery.configure(getApplication(),"3f76f382-d610-448c-a7ea-3d27451217e0");
		Adivery.prepareInterstitialAd(this,"633d5102-39bf-4c64-a672-f8f103debf10");
		
		Button b=(Button)  findViewById(R.id.b1);
		b.setOnClickListener(new View.OnClickListener(){
			@Override
			public void onClick(View v) {
				startActivity(new Intent(MainActivity.this,main2.class));
				if (Adivery.isLoaded("633d5102-39bf-4c64-a672-f8f103debf10")){
					Log.w("hi","h");
					Adivery.showAd("633d5102-39bf-4c64-a672-f8f103debf10");
				}else{
					Log.w("no","noo");
				}
			}
		});
		Button b2=(Button)  findViewById(R.id.b2);
		b2.setOnClickListener(new View.OnClickListener(){
			@Override
			public void onClick(View v) {
				startActivity(new Intent(MainActivity.this,main3.class));
			}
		});
		Button b3=(Button) findViewById(R.id.timer);
		b3.setOnClickListener(new OnClickListener(){
			@Override
			public void onClick(View v){
				startActivity(new Intent(MainActivity.this,timer.class));
			}
		});
		Button bsetb=(Button) findViewById(R.id.bset);
		bsetb.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v){
				startActivity(new Intent(MainActivity.this,settingj.class));
			}
		});
    }
}
