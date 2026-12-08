package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.widget.Button;
import android.widget.TextView;
import android.view.View.*;
import android.view.*;
import android.content.Intent;
import android.graphics.*;
import android.content.*;
import android.util.*;

public class amozesh1 extends Activity 
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.amoozesh1);
		toolbarj.tb2(this,"آموزش اول",Color.WHITE);
		
		TextView tv=(TextView) findViewById(R.id.tv1);
		SharedPreferences sp=getSharedPreferences("setting",MODE_PRIVATE);
		String tf=sp.getString("font","byekan.ttf");
		Log.w("tf:",tf);
		Typeface tf2=Typeface.createFromAsset(getAssets(),tf);
		tv.setTypeface(tf2);
		tv.setTextSize(sp.getInt("fs",89));
		
		try{TextView amm1=(TextView) findViewById(R.id.amm1);
		TextView tv2=(TextView) findViewById(R.id.tv2);
		Typeface tf1=Typeface.createFromAsset(getAssets(),"irannast.ttf");
		amm1.setTypeface(tf1);
		tv2.setTypeface(tf2);
		amm1.setTextSize(10+sp.getInt("fs",89));
			Log.w("amm1size=",(""+10+sp.getInt("fs",89)));
		}catch(Exception e){
			e.printStackTrace();
		}
		
		Log.e("فونت آموزش اول اجرا شد.","hh");
	}
}
