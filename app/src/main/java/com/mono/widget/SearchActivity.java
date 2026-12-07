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
 private int ink,bg;
 private int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
 private String norm(String s){return Normalizer.normalize(s.toLowerCase(new Locale("tr","TR")),Normalizer.Form.NFD).replaceAll("\\p{M}+","").replace('ı','i');}
 @Override public void onCreate(Bundle b){
 super.onCreate(b);widget=getIntent().getIntExtra("widget",-1);all=Store.all(this);
 LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(12),dp(12),dp(12),dp(12));ink=Store.color(this);bg=android.graphics.Color.luminance(ink)>.45?0xff171717:0xfffafafa;root.setBackgroundColor(bg);
 if(android.os.Build.VERSION.SDK_INT>=30){getWindow().setDecorFitsSystemWindows(false);root.setOnApplyWindowInsetsListener((v,in)->{android.graphics.Insets bars=in.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout());android.graphics.Insets ime=in.getInsets(WindowInsets.Type.ime());v.setPadding(dp(12)+bars.left,dp(16)+bars.top,dp(12)+bars.right,dp(12)+Math.max(bars.bottom,ime.bottom));return WindowInsets.CONSUMED;});WindowInsetsController ctl=getWindow().getInsetsController();if(ctl!=null){int mask=WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS|WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;ctl.setSystemBarsAppearance(bg==0xfffafafa?mask:0,mask);}}else{root.setFitsSystemWindows(true);getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);}
 LinearLayout header=new LinearLayout(this);header.setGravity(Gravity.CENTER_VERTICAL);
 TextView back=new TextView(this);back.setText("←");back.setTextSize(32);back.setTextColor(ink);back.setGravity(Gravity.CENTER);back.setContentDescription("Geri");header.addView(back,new LinearLayout.LayoutParams(dp(52),dp(52)));back.setOnClickListener(v->finish());
 query=new EditText(this);query.setSingleLine(true);query.setTextSize(Store.searchSize(this));query.setTextColor(ink);query.setHintTextColor(bg==0xfffafafa?0xff666666:0xffbbbbbb);query.setBackgroundTintList(android.content.res.ColorStateList.valueOf(ink));query.setHint("Kısayol ara...");query.setInputType(android.text.InputType.TYPE_CLASS_TEXT);header.addView(query,new LinearLayout.LayoutParams(0,dp(52),1));root.addView(header);
 ScrollView scroll=new ScrollView(this);results=new LinearLayout(this);results.setOrientation(LinearLayout.VERTICAL);scroll.addView(results);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);root.requestApplyInsets();
 query.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int c,int f){}public void onTextChanged(CharSequence s,int a,int b,int c){render(s.toString());}public void afterTextChanged(Editable e){}});
 render("");query.requestFocus();query.post(()->((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE)).showSoftInput(query,InputMethodManager.SHOW_IMPLICIT));
 }
 private void render(String input){results.removeAllViews();String needle=norm(input.trim());int count=0;
 for(Store.Item i:all){if(!norm(i.label+" "+i.value).contains(needle))continue;count++;
 LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);row.setMinimumHeight(dp(52));
 ImageView icon=new ImageView(this);icon.setImageBitmap(MonoIcons.draw(this,i.type,22));icon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);row.addView(icon,new LinearLayout.LayoutParams(dp(36),dp(52)));
 TextView name=new TextView(this);name.setText(i.label);name.setTextColor(ink);name.setTextSize(Store.listSize(this));name.setGravity(Gravity.CENTER_VERTICAL);row.addView(name,new LinearLayout.LayoutParams(0,-2,1));results.addView(row,new LinearLayout.LayoutParams(-1,-2));row.setOnClickListener(v->{if("folder".equals(i.type)){if(widget>=0){Store.prefs(this).edit().putString("folder"+widget,i.id).apply();MonoProvider.render(this,AppWidgetManager.getInstance(this),widget);}}else Store.open(this,i);finish();});}
 if(count==0){TextView empty=new TextView(this);empty.setText("Sonuç bulunamadı");empty.setTextSize(18);empty.setTextColor(ink);results.addView(empty);}
 }
}
