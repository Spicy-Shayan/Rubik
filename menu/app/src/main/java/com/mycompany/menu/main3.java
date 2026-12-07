package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.widget.Button;
import android.widget.TextView;
import android.view.View.*;
import android.view.*;
import android.content.Intent;
import android.text.util.*;
import android.webkit.*;
import java.net.*;
import android.net.*;

public class main3 extends Activity 
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.maine3);
		getActionBar().hide();
		toolbarj.tb(this,"درباره ما");
		
		TextView webtext=(TextView) findViewById(R.id.webtext);
		Linkify.addLinks(webtext,Linkify.ALL);
	
		TextView idtv=(TextView) findViewById(R.id.idtv);
		final Intent intent=new Intent(Intent.ACTION_VIEW,Uri.parse("https://shad.ir/shayan_eshaghi_spicy"));
		
		idtv.setOnClickListener(new OnClickListener(){
			@Override
			public void onClick(View v){
				startActivity(intent);
			}
		});
	}
}
