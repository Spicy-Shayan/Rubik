package com.mycompany.menu;

import android.app.*;
import android.os.*;
import android.widget.*;
import android.view.View.*;
import android.view.*;
import android.util.*;
import android.graphics.*;
import android.content.*;

public class timer extends Activity
{

	@Override
	protected void onCreate(Bundle SavedInstanceState){
		super.onCreate(SavedInstanceState);
		getActionBar().hide();
		setContentView(R.layout.timerx);
		final Button hr=(Button) findViewById(R.id.rh);
		final Button lr=(Button) findViewById(R.id.lh);
		final boolean[] is_rh_clicked={false};
		final boolean[] is_rh_relased={false};
		final boolean[] is_lh_clicked={false};
		final boolean[] is_lh_relased={false};
		final ImageView rl=(ImageView) findViewById(R.id.lamp_left);
		final ImageView ll=(ImageView) findViewById(R.id.lamp_right);
		final ImageView ml=(ImageView) findViewById(R.id.lamp_middle);
		final Button rb=(Button) findViewById(R.id.resetb);
		final Button recb=(Button) findViewById(R.id.recordb);
		final Button rmvrb=(Button) findViewById(R.id.rmvrecordb);
		final TextView r_tv=(TextView) findViewById(R.id.record_tv);
		final ntimer nt=new ntimer(ml);
		final SharedPreferences sp=getSharedPreferences("records",MODE_PRIVATE);
		final CharSequence[] chrnmtr_time={nt.chrnmtr.getText()};
		final int record[]={sp.getInt("best_record",-1)};
		
		final update_system ud_s=new update_system(r_tv,sp,record);
		ud_s.update();
		
		rmvrb.setOnClickListener(new OnClickListener(){
			@Override
			public void onClick(View v){
				sp.edit().putInt("best_record",-1).apply();
				ud_s.update();
			}
		});
		
		recb.setOnClickListener(new OnClickListener(){
			public void onClick(View v){
				if (nt.is_start[0]==false){
				chrnmtr_time[0]=nt.chrnmtr.getText();
				int chrnmtr_time_int=Integer.parseInt(chrnmtr_time[0].toString().replace(":",""));
				Log.w("chrnm",chrnmtr_time[0].toString());
				if (record[0]!=-1){
					if (record[0]>chrnmtr_time_int){
					Log.w("record",chrnmtr_time_int+"");
				sp.edit().putInt("best_record",chrnmtr_time_int).apply();
				}
				}else{
					Log.w("ran","line 49");
					Log.w("record",chrnmtr_time_int+"");
					sp.edit().putInt("best_record",chrnmtr_time_int).apply();
				}
				}
			}
		});
		rb.setOnClickListener(new OnClickListener(){
				@Override
				public void onClick(View v){
					if (nt.is_start[0]==false){
						nt.reset();
						ml.setBackgroundResource(R.drawable.hands_circle);
					}
				}
			});
		hr.setOnTouchListener(new OnTouchListener(){
				@Override
				public boolean onTouch(View v,final MotionEvent event){
					runOnUiThread(new Runnable(){
							@Override
							public void run(){
								Log.w("rh_click",is_rh_clicked[0]+"");
								if (event.getAction()==MotionEvent.ACTION_DOWN){
									is_rh_clicked[0]=true;
									nt.pro2();
									//rl.setBackgroundResource(R.drawable.hands_circle);
									if(is_lh_clicked[0]){
										ml.setBackgroundResource(R.drawable.yellow_circle);
									}
									/*if(is_lh_clicked[0]){
										nt.pro1();
										ll.setBackgroundResource(R.drawable.hands_circle_clicked);
										rl.setBackgroundResource(R.drawable.hands_circle_clicked);
									(((((}}	//ml.setBackgroundResource(R.drawable.hands_circle_clicked);
									}*/
									/*if(is_lh_relased[0]){
										ml.setBackgroundResource(R.drawable.yellow_circle);
									}*/
									try{
										if (rl==null){
											Log.w(",sh","sssssssssssssss");
										}
										else{
											Log.w("sh","hhhhhhhhhhhhhhh");
										}

										rl.setBackgroundResource(R.drawable.hands_circle_clicked);
									}catch(Exception e){
										Log.w("error reason:",e);
									}
								}else if(event.getAction()==MotionEvent.ACTION_UP){
									is_rh_relased[0]= true;
									if(is_lh_clicked[0]){
										nt.pro1();
										is_lh_relased[0]=false;
									}
									//if (is_lh_relased[0]){
										//nt.pro1();
									//}
									is_rh_clicked[0]=false;
									rl.setBackgroundResource(R.drawable.hands_circle);
								}
							}
						});
					return true;
				}
			});

		lr.setOnTouchListener(new OnTouchListener(){
				@Override
				public boolean onTouch(View v,final MotionEvent event2){
					runOnUiThread(new Runnable(){
							@Override
							public void run(){
								if (event2.getAction()==MotionEvent.ACTION_DOWN){
									is_lh_clicked[0]=true;
									nt.pro2();
									ll.setBackgroundResource(R.drawable.hands_circle);
									if(is_rh_clicked[0]){
										ml.setBackgroundResource(R.drawable.yellow_circle);
										}
									/*if(is_rh_clicked[0]){
										nt.pro1();
										Log.w("done","92");
										ll.setBackgroundResource(R.drawable.hands_circle_clicked);
										rl.setBackgroundResource(R.drawable.hands_circle_clicked);
										//ml.setBackgroundResource(R.drawable.hands_circle_clicked);
										Log.w("done","95");
									}*/
									if(is_rh_clicked[0]){
										ml.setBackgroundResource(R.drawable.yellow_circle);
									}
									try{
										if (rl==null){
											Log.w(",sh","sssssssssssssss");
										}
										else{
											Log.w("sh","hhhhhhhhhhhhhhh");
										}

										ll.setBackgroundResource(R.drawable.hands_circle_clicked);
									}catch(Exception e){
										Log.w("error reason:",e);
									}
								}else if(event2.getAction()==MotionEvent.ACTION_UP){
									is_lh_clicked[0]=false;
									is_lh_relased[0]= true;
									if(is_rh_clicked[0]){
										nt.pro1();
									}
									/*if (is_rh_relased[0]){
										nt.pro1();
									}*/
									
									ll.setBackgroundResource(R.drawable.hands_circle);
								}
							}
						});
					return true;
				}
			});
	}
	class update_system{
		TextView r_tv;
		SharedPreferences sp;
		int record[];
		public update_system(TextView r_tvc,SharedPreferences spc,int recordc[]){
			r_tv=r_tvc;
			sp=spc;
			record=recordc;
	}
	public void update(){
		try{
		record[0]=sp.getInt("best_record",-1);
		Log.w("the best_record(record[0]) is",record[0]+"");
		if (record[0]!=-1){
			r_tv.setText("رکورد شما:"+record[0]);
		}else{
			Log.w("the best_record is",-1+"");
		}
		
	}catch(Exception e){
		Log.w("eror",e);
		sp.edit().putInt("best_record",0).apply();
		record[0]=sp.getInt("best_record",0);
		r_tv.setText("رکورد شما:"+record[0]);
	}
	}
	}
	//--------------------------------------------
	class ntimer{
		ImageView ml=ml;
		final long rt[]={SystemClock.elapsedRealtime()};
		final Chronometer chrnmtr=(Chronometer) findViewById(R.id.chrnmtr2);
		final boolean[] is_start={false};
		final boolean[] sefre={true};
		final long bsch[]={chrnmtr.getBase()};
		final ch nch=new ch();
		final String sbsch[]={""+chrnmtr.getBase()};
		class ch{
			public void startch(){
				long mydream=bsch[0]+(SystemClock.elapsedRealtime()-rt[0]);
				chrnmtr.setBase(mydream);
				chrnmtr.start();
				is_start[0]=true;
				sefre[0]=false;
			}
			public void stopch(){
				chrnmtr.stop();
				rt[0]=SystemClock.elapsedRealtime();
				is_start[0]=false;
			}
		}
		public ntimer(ImageView mlc){
			ml=mlc;
			Log.w("dhsj","dhcundfuf");
			Log.w("basechsssssss:",sbsch[0]);
		}
		public void pro1(){
			if (is_start[0]==false && sefre[0]){
				ml.setBackgroundResource(R.drawable.hands_circle_clicked);
				nch.startch();
			}
		}
		public void pro2(){
			if (is_start[0]){
				nch.stopch();
				runOnUiThread(new Runnable(){
						@Override
						public void run(){
							ml.setBackgroundResource(R.drawable.yellow_circle);
						}
					});
			}
		}
		public void reset(){
			rt[0]=SystemClock.elapsedRealtime();
			chrnmtr.setBase(rt[0]);
			sefre[0]=true;
			is_start[0]=false;
			bsch[0]=chrnmtr.getBase();
		}
	}
}
