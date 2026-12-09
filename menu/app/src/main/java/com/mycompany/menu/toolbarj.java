package com.mycompany.menu;
import android.app.*;
import android.os.*;
import android.widget.*;

public class toolbarj
{
	public static void tb(Activity a,String title){
		a.getActionBar().hide();
		Toolbar tb=(Toolbar) a.findViewById(R.id.tb);
		
		try{
			tb.setTitle(title);
			
		}catch(Exception e){
			
			
		}
		}
	
	public static void tb2(Activity a,String title,int color){
		a.getActionBar().hide();
		Toolbar tb=(Toolbar) a.findViewById(R.id.tb);

		try{
			tb.setTitle(title);
			tb.setTitleTextColor(color);
		}catch(Exception e){

		}
	}
}
