package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.widget.*;
import android.view.*;
import android.view.View.*;
import android.graphics.*;
import android.content.*;
import android.util.*;
import android.widget.SeekBar.*;

public class settingj extends Activity
{
	@Override
	protected void onCreate(Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		setContentView(R.layout.setting);
		getActionBar().hide();
		toolbarj.tb(this,"تنظیمات");
		TextView fofaj=(TextView) findViewById(R.id.fofa);
		final SharedPreferences sp=getSharedPreferences("setting",MODE_PRIVATE);
		SharedPreferences sp2=getSharedPreferences("datas",MODE_PRIVATE);
		
		if (sp2.getBoolean("isfrop",true)){
			sp.edit().putInt("fs",15).apply();
			AlertDialog.Builder ad=new AlertDialog.Builder(settingj.this);
			ad.setTitle("خوش آمدید!");
			ad.setMessage("به برنامه آموزش مبتدی مکعب روبیک خوش آمدید! در این برنامه شما قدم به قدم یاد می گیرید که چطور مکعب روبیک 3×3 را حل کنید! برای شروع، لطفا یک فونت انتخاب کنید و اندازه متن را مشخص کنید.");
			ad.setPositiveButton("باشه",null);
			ad.show();
			sp2.edit().putBoolean("isfrop",false).apply();
		}
		Log.w("settingj","isfrop is:"+sp2.getBoolean("isfrop",true));
		
		Button fon1=(Button) findViewById(R.id.fo1);
		try{fon1.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v){
				TextView fofaj=(TextView) findViewById(R.id.fofa);
				
				
				sp.edit().putString("font","byekan.ttf").apply();
				String fo=sp.getString("font","byekan.ttf");
				fofaj.setText("فونت فعال:یکان");
				Typeface tf=Typeface.createFromAsset(getAssets(),fo);
				fofaj.setTypeface(tf);
			}
		});
		
		Button fon2=(Button) findViewById(R.id.fo2);
		fon2.setOnClickListener(new OnClickListener() {
				@Override
				public void onClick(View v){
					TextView fofaj=(TextView) findViewById(R.id.fofa);
					fofaj.setText("فونت فعال:دست نویس");
					Typeface tf2=Typeface.createFromAsset(getAssets(),"dast_nevis.ttf");
					SharedPreferences sp=getSharedPreferences("setting",MODE_PRIVATE);
					sp.edit().putString("font","dast_nevis.ttf").apply();
					String fo=sp.getString("font","dast_nevis.ttf");
					Typeface tf=Typeface.createFromAsset(getAssets(),fo);
					fofaj.setTypeface(tf);
				}
			});
		String fo=sp.getString("font","byekan.ttf");
		
		if (fo.equals("byekan.ttf")){
			fofaj.setText("فونت فعال:یکان");
			Typeface tf2=Typeface.createFromAsset(getAssets(),"byekan.ttf");
			fofaj.setTypeface(tf2);
		}else{
			fofaj.setText("فونت فعال:دست نویس");
			Typeface tf2=Typeface.createFromAsset(getAssets(),"dast_nevis.ttf");
			fofaj.setTypeface(tf2);
		}
		}catch(Exception e){
			e.printStackTrace();
		}

		Log.e("فونت آموزش اول اجرا شد.","hh");
		
		//font size with seekbar
		final int[] fs={0};
		final int[] fssh={0};
		final TextView tsfs=(TextView) findViewById(R.id.test_fsize);
		final TextView tsfsint=(TextView) findViewById(R.id.test_fsizeint);
		final SeekBar sk=(SeekBar) findViewById(R.id.font_ssb);
		
		tsfsint.setText(sp.getInt("fs",40)+"");
		
		try{
			tsfs.setTextSize(sp.getInt("fs",40));
		}catch(Exception e){
			Log.w("moshkel:",e);
		}
		sk.setMax(50);
		sk.setProgress(sp.getInt("fs",40)-10);
		sk.setOnSeekBarChangeListener(new OnSeekBarChangeListener(){
			@Override
			public void onStartTrackingTouch(SeekBar sb){
				
			}
			
			@Override
			public void onStopTrackingTouch(SeekBar sb){
				tsfs.setTextSize(sp.getInt("fs",4));
			}
			
			@Override
			public void onProgressChanged(SeekBar sb,int i,boolean b){
				fssh[0]=sk.getProgress()+10;
				tsfsint.setText(fssh[0]+"");
				sp.edit().putInt("fs",fssh[0]).apply();
			}
		});
		
		Button dfltb=(Button) findViewById(R.id.dfb);
		dfltb.setOnClickListener(new OnClickListener(){
			@Override
			public void onClick(View v){
				fssh[0]=5;
				sp.edit().putInt("fs",fssh[0]).apply();
				sk.setProgress(fssh[0]);
				tsfs.setTextSize(sp.getInt("fs",4));
			}
		});
	}
}
