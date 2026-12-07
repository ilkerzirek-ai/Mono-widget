package com.mono.widget;
import android.content.Context;
import android.graphics.*;
final class MonoIcons {
 static Bitmap draw(Context c,String kind,int dp){
 int size=Math.max(24,Math.round(dp*c.getResources().getDisplayMetrics().density));
 Bitmap b=Bitmap.createBitmap(size,size,Bitmap.Config.ARGB_8888);
 Canvas cv=new Canvas(b);cv.scale(size/24f,size/24f);
 Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);p.setColor(Store.color(c));p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1.65f);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);
 switch(kind){
 case "folder": path(cv,p,2,6,9,6,11,8,22,8,22,19,2,19,2,6);break;
 case "app":for(int x:new int[]{3,13})for(int y:new int[]{3,13})cv.drawRoundRect(x,y,x+8,y+8,1.6f,1.6f,p);break;
 case "person":cv.drawCircle(12,7,3.8f,p);cv.drawRoundRect(4,13,20,21,4,4,p);break;
 case "web":cv.drawCircle(12,12,9,p);cv.drawOval(8,3,16,21,p);cv.drawLine(3,12,21,12,p);break;
 case "back":path(cv,p,12,4,4,12,12,20);cv.drawLine(4,12,21,12,p);break;
 case "next":path(cv,p,9,5,16,12,9,19);break;
 case "settings":cv.drawCircle(12,12,7,p);cv.drawCircle(12,12,2.7f,p);for(int i=0;i<8;i++){double a=i*Math.PI/4;cv.drawLine(12+7*(float)Math.cos(a),12+7*(float)Math.sin(a),12+10*(float)Math.cos(a),12+10*(float)Math.sin(a),p);}break;
 default:cv.drawCircle(12,12,8,p);
 }
 return b;
 }
 static void path(Canvas c,Paint p,float... xy){Path v=new Path();v.moveTo(xy[0],xy[1]);for(int i=2;i<xy.length;i+=2)v.lineTo(xy[i],xy[i+1]);c.drawPath(v,p);}
}