package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.widget.Button;
import android.view.View;
import android.view.*;
import android.view.View.*;
import android.content.Intent;
import android.widget.*;
import com.adivery.sdk.*;

public class main2 extends Activity 
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.maine2);
		
		toolbarj.tb(this,"آموزش ها");
		
		Button b3=(Button) findViewById(R.id.b3);
		b3.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v){
				startActivity(new Intent(main2.this,amozesh1.class));
			}
		});
		Button b4=(Button) findViewById(R.id.b4);
		b4.setOnClickListener(new OnClickListener() {
				@Override
				public void onClick(View v){
					startActivity(new Intent(main2.this,amozesh2.class));
				}
			});
		Button b5=(Button) findViewById(R.id.b5);
		b5.setOnClickListener(new OnClickListener() {
				@Override
				public void onClick(View v){
					startActivity(new Intent(main2.this,amozesh3.class));
				}
			});
		Button b6=(Button) findViewById(R.id.b6);
		b6.setOnClickListener(new OnClickListener() {
				@Override
				public void onClick(View v){
					startActivity(new Intent(main2.this,amozesh4.class));
				}
			});
		Button b7=(Button) findViewById(R.id.b7);
		b7.setOnClickListener(new OnClickListener() {
				@Override
				public void onClick(View v){
					startActivity(new Intent(main2.this,amozesh5.class));
				}
			});
		Button b8=(Button) findViewById(R.id.b8);
		b8.setOnClickListener(new OnClickListener() {
				@Override
				public void onClick(View v){
					startActivity(new Intent(main2.this,amozesh6.class));
				}
			});
		Button b9=(Button) findViewById(R.id.b9);
		b9.setOnClickListener(new OnClickListener() {
				@Override
				public void onClick(View v){
					startActivity(new Intent(main2.this,amozesh7.class));
				}
			});
    }
}
