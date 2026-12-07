package com.mono.widget;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.os.Bundle;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import java.util.*;
import java.text.Normalizer;

public class SearchActivity extends Activity {
 private LinearLayout results;
 private EditText query;
 private ArrayList<Store.Item> all;
 private int widget;
 private int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
 private String norm(String s){return Normalizer.normalize(s.toLowerCase(new Locale("tr","TR")),Normalizer.Form.NFD).replaceAll("\\p{M}+","").replace('ı','i');}
 @Override public void onCreate(Bundle b){
 super.onCreate(b);widget=getIntent().getIntExtra("widget",-1);all=Store.all(this);
 LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(12),dp(12),dp(12),dp(12));root.setBackgroundColor(0xff171717);
 LinearLayout header=new LinearLayout(this);header.setGravity(Gravity.CENTER_VERTICAL);
 TextView back=new TextView(this);back.setText("←");back.setTextSize(32);back.setTextColor(-1);back.setGravity(Gravity.CENTER);back.setContentDescription("Geri");header.addView(back,new LinearLayout.LayoutParams(dp(52),dp(52)));back.setOnClickListener(v->finish());
 query=new EditText(this);query.setSingleLine(true);query.setTextSize(22);query.setTextColor(-1);query.setHintTextColor(0xffbbbbbb);query.setHint("Kısayol ara...");query.setInputType(android.text.InputType.TYPE_CLASS_TEXT);header.addView(query,new LinearLayout.LayoutParams(0,dp(52),1));root.addView(header);
 ScrollView scroll=new ScrollView(this);results=new LinearLayout(this);results.setOrientation(LinearLayout.VERTICAL);scroll.addView(results);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);
 query.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int c,int f){}public void onTextChanged(CharSequence s,int a,int b,int c){render(s.toString());}public void afterTextChanged(Editable e){}});
 render("");query.requestFocus();query.post(()->((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE)).showSoftInput(query,InputMethodManager.SHOW_IMPLICIT));
 }
 private void render(String input){results.removeAllViews();String needle=norm(input.trim());int count=0;
 for(Store.Item i:all){if(!norm(i.label+" "+i.value).contains(needle))continue;count++;
 LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);row.setMinimumHeight(dp(52));
 TextView icon=new TextView(this);icon.setText(Store.symbol(i));icon.setTextColor(-1);icon.setTextSize(22);icon.setGravity(Gravity.CENTER);row.addView(icon,new LinearLayout.LayoutParams(dp(36),dp(52)));
 TextView name=new TextView(this);name.setText(i.label);name.setTextColor(-1);name.setTextSize(22);name.setGravity(Gravity.CENTER_VERTICAL);row.addView(name,new LinearLayout.LayoutParams(0,-2,1));results.addView(row,new LinearLayout.LayoutParams(-1,-2));row.setOnClickListener(v->{if("folder".equals(i.type)){if(widget>=0){Store.prefs(this).edit().putString("folder"+widget,i.id).apply();MonoProvider.render(this,AppWidgetManager.getInstance(this),widget);}}else Store.open(this,i);finish();});}
 if(count==0){TextView empty=new TextView(this);empty.setText("Sonuç bulunamadı");empty.setTextSize(18);empty.setTextColor(-1);results.addView(empty);}
 }
}
