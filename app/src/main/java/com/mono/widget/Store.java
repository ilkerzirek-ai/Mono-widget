package com.mono.widget;
import android.content.*;
import org.json.*;
import java.util.*;
final class Store {
 static android.content.SharedPreferences prefs(Context c){return c.getSharedPreferences("mono",0);}
 static class Item {
 String id,parent,type,label,value;
 Item(String p,String t,String l,String v){id=UUID.randomUUID().toString();parent=p;type=t;label=l;value=v;}
 Item(JSONObject o){id=o.optString("id");parent=o.optString("parent");type=o.optString("type");label=o.optString("label");value=o.optString("value");}
 JSONObject json(){JSONObject o=new JSONObject();try{o.put("id",id).put("parent",parent).put("type",type).put("label",label).put("value",value);}catch(JSONException e){throw new IllegalStateException(e);}return o;}
 }
 static ArrayList<Item> all(Context c){ArrayList<Item> a=new ArrayList<>();try{JSONArray j=new JSONArray(prefs(c).getString("items","[]"));for(int i=0;i<j.length();i++)a.add(new Item(j.getJSONObject(i)));}catch(JSONException ignored){}return a;}
 static void save(Context c,ArrayList<Item> a){JSONArray j=new JSONArray();for(Item i:a)j.put(i.json());prefs(c).edit().putString("items",j.toString()).apply();MonoProvider.refresh(c);}
 static ArrayList<Item> children(Context c,String p){ArrayList<Item> a=new ArrayList<>();for(Item i:all(c))if(i.parent.equals(p))a.add(i);return a;}
 static Item find(Context c,String id){for(Item i:all(c))if(i.id.equals(id))return i;return null;}
 static String folder(Context c,int w){String f=prefs(c).getString("folder"+w,"");return f.isEmpty()||find(c,f)!=null?f:"";}
 static int color(Context c){return prefs(c).getInt("textColor",prefs(c).getBoolean("darkText",false)?0xff111111:0xffffffff);}
 static int listSize(Context c){return Math.max(14,Math.min(28,prefs(c).getInt("listSize",22)));}
 static int titleSize(Context c){return Math.max(16,Math.min(28,prefs(c).getInt("titleSize",24)));}
 static int searchSize(Context c){return Math.max(14,Math.min(28,prefs(c).getInt("searchSize",20)));}
 static String symbol(Item i){switch(i.type){case "folder":return "▱";case "app":return "▦";case "person":return "♙";default:return "↗";}}
 static void open(Context c,Item i){try{Intent in;switch(i.type){case "app":in=Intent.makeMainActivity(ComponentName.unflattenFromString(i.value));break;case "person":in=new Intent(Intent.ACTION_DIAL,android.net.Uri.fromParts("tel",i.value,null));break;case "web":in=new Intent(Intent.ACTION_VIEW,android.net.Uri.parse(i.value));break;default:return;}in.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);c.startActivity(in);}catch(Exception e){android.widget.Toast.makeText(c,"Kısayol açılamadı",0).show();}}
}