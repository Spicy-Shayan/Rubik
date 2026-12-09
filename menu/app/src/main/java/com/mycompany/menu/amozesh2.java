package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.graphics.*;
import android.content.*;
import android.widget.*;
import android.util.*;

public class amozesh2 extends Activity 
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.amoozesh2);
		toolbarj.tb2(this,"آموزش دوم",Color.WHITE);
		TextView tv=(TextView) findViewById(R.id.tv);
		TextView tv1=(TextView) findViewById(R.id.tv1);
		TextView tv2=(TextView) findViewById(R.id.tv2);
		TextView tv3=(TextView) findViewById(R.id.tv3);
		TextView tv4=(TextView) findViewById(R.id.tv4);
		TextView tv5=(TextView) findViewById(R.id.tv5);
		SharedPreferences sp=getSharedPreferences("setting",MODE_PRIVATE);
		
		tv.setTextSize(10+sp.getInt("fs",89));
		tv1.setTextSize(sp.getInt("fs",89));
		tv2.setTextSize(sp.getInt("fs",89));
		tv3.setTextSize(sp.getInt("fs",89));
		tv5.setTextSize(sp.getInt("fs",89));
		
		try{String tf=sp.getString("font","byekan.ttf");
		Typeface tf2=Typeface.createFromAsset(getAssets(),tf);
		Typeface tf3=Typeface.createFromAsset(getAssets(),"irannast.ttf");
		tv.setTypeface(tf3);
		tv1.setTypeface(tf2);
		tv2.setTypeface(tf2);
		tv3.setTypeface(tf2);
		tv4.setTypeface(tf3);
		tv5.setTypeface(tf2);
		}catch(Exception e){
			e.printStackTrace();
		}

		Log.e("فونت آموزش دوم اجرا شد.","hh");
	}
}
