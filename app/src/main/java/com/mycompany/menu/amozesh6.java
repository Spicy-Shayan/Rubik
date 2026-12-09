package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.graphics.*;
import android.content.*;
import android.widget.*;
import android.util.*;

public class amozesh6 extends Activity 
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.amoozesh6);
		toolbarj.tb2(this,"آموزش ششم",Color.WHITE);
		TextView tv=(TextView) findViewById(R.id.tv1);
		TextView tv2=(TextView) findViewById(R.id.tv2);
		TextView tv3=(TextView) findViewById(R.id.tv3);
		
		SharedPreferences sp=getSharedPreferences("setting",MODE_PRIVATE);
		try{
			String tf=sp.getString("font","byekan.ttf");
			Typeface tf2=Typeface.createFromAsset(getAssets(),tf);
			Typeface tf3=Typeface.createFromAsset(getAssets(),"irannast.ttf");
			tv.setTypeface(tf3);
			tv2.setTypeface(tf2);
			tv3.setTypeface(tf2);

			tv.setTextSize(10+sp.getInt("fs",89));
			tv2.setTextSize(sp.getInt("fs",89));
			tv3.setTextSize(sp.getInt("fs",89));
		}catch(Exception e){
			e.printStackTrace();
		}

		Log.e("فونت آموزش ششم اجرا شد.","hh");
	}
}
