package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.*;
import android.widget.*;
import android.util.*;

public class amozesh7 extends Activity 
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.amoozesh7);
		toolbarj.tb2(this,"آموزش هفتم",Color.WHITE);
		TextView tv=(TextView) findViewById(R.id.tv1);
		TextView tv2=(TextView) findViewById(R.id.tv2);
		TextView tv3=(TextView) findViewById(R.id.tv3);
		TextView tv4=(TextView) findViewById(R.id.tv4);
		TextView tv5=(TextView) findViewById(R.id.tv5);
		TextView tv6=(TextView) findViewById(R.id.tv6);
		
		SharedPreferences sp=getSharedPreferences("setting",MODE_PRIVATE);
		try{String tf=sp.getString("font","byekan.ttf");
		Typeface tf2=Typeface.createFromAsset(getAssets(),tf);
		Typeface tf3=Typeface.createFromAsset(getAssets(),"irannast.ttf");
		
		tv.setTypeface(tf3);
		tv2.setTypeface(tf2);
		tv3.setTypeface(tf2);
		tv4.setTypeface(tf2);
		tv5.setTypeface(tf2);
		tv6.setTypeface(tf2);
		
		tv.setTextSize(10+sp.getInt("fs",89));
		tv2.setTextSize(sp.getInt("fs",89));
		tv3.setTextSize(sp.getInt("fs",89));
		tv4.setTextSize(sp.getInt("fs",89));
		tv5.setTextSize(sp.getInt("fs",89));
		tv6.setTextSize(sp.getInt("fs",89));
			
		}catch(Exception e){
			e.printStackTrace();
		}

		Log.e("فونت آموزش هفتم اجرا شد.","hh");
	}
}
