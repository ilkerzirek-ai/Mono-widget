package com.mono.widget;
import android.content.*;
import android.widget.*;
import java.util.*;
public class MonoService extends RemoteViewsService {
 @Override public RemoteViewsFactory onGetViewFactory(Intent intent){return new Factory(this,intent.getIntExtra("widget",-1));}
 static class Factory implements RemoteViewsFactory {
 Context c;int w;ArrayList<Store.Item> a=new ArrayList<>();
 Factory(Context c,int w){this.c=c;this.w=w;}
 public void onCreate(){}
 public void onDataSetChanged(){a=Store.children(c,Store.folder(c,w));}
 public void onDestroy(){a.clear();}
 public int getCount(){return a.size();}
 public RemoteViews getViewAt(int p){if(p<0||p>=a.size())return null;Store.Item i=a.get(p);RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget_row);v.setImageViewBitmap(R.id.symbol,MonoIcons.draw(c,i.type,18));v.setImageViewBitmap(R.id.chevron,MonoIcons.draw(c,"next",12));v.setViewVisibility(R.id.chevron,"folder".equals(i.type)?android.view.View.VISIBLE:android.view.View.GONE);v.setTextViewText(R.id.label,i.label);v.setTextViewTextSize(R.id.label,android.util.TypedValue.COMPLEX_UNIT_SP,Store.listSize(c));if(android.os.Build.VERSION.SDK_INT>=31){v.setViewLayoutHeight(R.id.row,Math.max(36,Store.listSize(c)+22),android.util.TypedValue.COMPLEX_UNIT_DIP);}v.setTextColor(R.id.label,Store.color(c));v.setOnClickFillInIntent(R.id.row,new Intent().putExtra("item",i.id));return v;}
 public RemoteViews getLoadingView(){return null;}
 public int getViewTypeCount(){return 1;}
 public long getItemId(int p){return p;}
 public boolean hasStableIds(){return false;}
 }
}