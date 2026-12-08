package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.graphics.*;
import android.widget.*;
import android.content.*;
import android.util.*;

public class amozesh4 extends Activity 
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.amoozesh4);
		toolbarj.tb2(this,"آموزش چهارم",Color.WHITE);
		TextView tv=(TextView) findViewById(R.id.tv1);
		SharedPreferences sp=getSharedPreferences("setting",MODE_PRIVATE);
		String tf=sp.getString("font","byekan.ttf");
		Typeface tf2=Typeface.createFromAsset(getAssets(),tf);
		tv.setTypeface(tf2);
		tv.setTextSize(sp.getInt("fs",89));

		try{TextView amm1=(TextView) findViewById(R.id.amm1);
		Typeface tf1=Typeface.createFromAsset(getAssets(),"irannast.ttf");
		amm1.setTypeface(tf1);
		amm1.setTextSize(10+sp.getInt("fs",89));
		}catch(Exception e){
			e.printStackTrace();
		}

		Log.e("فونت آموزش چهارم اجرا شد.","hh");

	}
}
