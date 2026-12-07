package com.mono.widget;
import android.app.*;
import android.appwidget.*;
import android.content.*;
import android.net.Uri;
import android.widget.RemoteViews;
public class MonoProvider extends AppWidgetProvider {
 static final String CLICK="com.mono.widget.CLICK", BACK="com.mono.widget.BACK";
 static void refresh(Context c){AppWidgetManager m=AppWidgetManager.getInstance(c);for(int w:m.getAppWidgetIds(new ComponentName(c,MonoProvider.class)))render(c,m,w);}
 static Intent command(Context c,int w,String action){return new Intent(c,MonoProvider.class).setAction(action).setData(Uri.parse("mono://"+action+"/"+w)).putExtra("widget",w);}
 static void render(Context c,AppWidgetManager m,int w){
 RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);String f=Store.folder(c,w);Store.Item item=Store.find(c,f);
 v.setTextViewText(R.id.title,item==null?"Mono":item.label);
 for(int id:new int[]{R.id.title,R.id.empty,R.id.search})v.setTextColor(id,Store.color(c));
 v.setTextViewTextSize(R.id.title,android.util.TypedValue.COMPLEX_UNIT_SP,Store.titleSize(c));
 v.setTextViewTextSize(R.id.search,android.util.TypedValue.COMPLEX_UNIT_SP,Store.searchSize(c));
 v.setTextViewTextSize(R.id.empty,android.util.TypedValue.COMPLEX_UNIT_SP,Store.listSize(c));
 v.setImageViewBitmap(R.id.back,MonoIcons.draw(c,"back",30));
 v.setImageViewBitmap(R.id.settings,MonoIcons.draw(c,"settings",24));
 v.setViewVisibility(R.id.back,item==null?android.view.View.GONE:android.view.View.VISIBLE);
 Intent adapter=new Intent(c,MonoService.class).putExtra("widget",w).setData(Uri.parse("mono://list/"+w));
 v.setRemoteAdapter(R.id.items,adapter);v.setEmptyView(R.id.items,R.id.empty);
 v.setPendingIntentTemplate(R.id.items,PendingIntent.getBroadcast(c,w,command(c,w,CLICK),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_MUTABLE));
 v.setOnClickPendingIntent(R.id.back,PendingIntent.getBroadcast(c,w,command(c,w,BACK),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE));
 Intent edit=new Intent(c,MainActivity.class).putExtra("widget",w).setData(Uri.parse("mono://edit/"+w));
 v.setOnClickPendingIntent(R.id.settings,PendingIntent.getActivity(c,w,edit,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE));
 Intent search=new Intent(c,SearchActivity.class).setData(Uri.parse("mono://search/"+w)).putExtra("widget",w);
 v.setOnClickPendingIntent(R.id.search,PendingIntent.getActivity(c,w,search,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE));
 m.updateAppWidget(w,v);m.notifyAppWidgetViewDataChanged(w,R.id.items);
 }
 @Override public void onUpdate(Context c,AppWidgetManager m,int[] ids){for(int w:ids)render(c,m,w);}
 @Override public void onAppWidgetOptionsChanged(Context c,AppWidgetManager m,int w,android.os.Bundle options){render(c,m,w);}
 @Override public void onDeleted(Context c,int[] ids){for(int w:ids)Store.prefs(c).edit().remove("folder"+w).apply();}
 @Override public void onReceive(Context c,Intent in){super.onReceive(c,in);int w=in.getIntExtra("widget",-1);if(w<0)return;String action=in.getAction();String f=Store.folder(c,w);Store.Item current=Store.find(c,f);
 if(BACK.equals(action)){Store.prefs(c).edit().putString("folder"+w,current==null?"":current.parent).apply();render(c,AppWidgetManager.getInstance(c),w);}
 else if(CLICK.equals(action)){Store.Item i=Store.find(c,in.getStringExtra("item"));if(i==null||!i.parent.equals(f))return;if("folder".equals(i.type)){Store.prefs(c).edit().putString("folder"+w,i.id).apply();render(c,AppWidgetManager.getInstance(c),w);}else Store.open(c,i);}
 }
}