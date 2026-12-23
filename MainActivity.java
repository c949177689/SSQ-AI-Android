package com.example.ssqai;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.os.Handler;
import android.os.Looper;
import org.json.*;
import java.io.*;
import java.net.*;
import java.util.*;

public class MainActivity extends Activity {
    private WebView webView;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        webView=new WebView(this);
        WebSettings s=webView.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.addJavascriptInterface(new Bridge(),"Android");
        setContentView(webView); webView.loadUrl("file:///android_asset/index.html");
    }
    private class Bridge {
        @JavascriptInterface public void syncDraws() {
            new Thread(() -> {
                try {
                    String endpoint="https://www.cwl.gov.cn/cwl_admin/front/cwlkj/search/kjxx/findDrawNotice?name=ssq&issueCount=100";
                    HttpURLConnection c=(HttpURLConnection)new URL(endpoint).openConnection();
                    c.setRequestMethod("GET"); c.setConnectTimeout(12000); c.setReadTimeout(15000);
                    c.setRequestProperty("Accept","application/json");
                    c.setRequestProperty("User-Agent","Mozilla/5.0 (Linux; Android 11) AppleWebKit/537.36 Chrome/120 Mobile Safari/537.36");
                    c.setRequestProperty("Referer","https://www.cwl.gov.cn/");
                    int code=c.getResponseCode(); if(code!=200) throw new Exception("HTTP "+code);
                    BufferedReader r=new BufferedReader(new InputStreamReader(c.getInputStream(),"UTF-8"));
                    StringBuilder b=new StringBuilder(); String line; while((line=r.readLine())!=null)b.append(line); r.close(); c.disconnect();
                    JSONObject root=new JSONObject(b.toString()); JSONArray arr=root.optJSONArray("result");
                    if(arr==null || arr.length()==0) throw new Exception("接口没有返回开奖列表");
                    JSONArray out=new JSONArray();
                    for(int i=0;i<arr.length();i++){
                        JSONObject x=arr.getJSONObject(i);
                        String issue=x.optString("code",x.optString("issue",""));
                        String date=x.optString("date",x.optString("开奖日期",""));
                        String red=x.optString("red",""); String blue=x.optString("blue","");
                        if(red.isEmpty() || blue.isEmpty()) continue;
                        JSONArray ra=new JSONArray(), ba=new JSONArray();
                        for(String n:red.split(",")) { try {int v=Integer.parseInt(n.trim()); if(v>=1&&v<=33)ra.put(v);}catch(Exception ignored){} }
                        for(String n:blue.split(",")) { try {int v=Integer.parseInt(n.trim()); if(v>=1&&v<=16)ba.put(v);}catch(Exception ignored){} }
                        if(ra.length()==6&&ba.length()==1){
                            JSONObject d=new JSONObject(); d.put("period",issue); d.put("date",date); d.put("red",ra); d.put("blue",ba); out.put(d);
                        }
                    }
                    if(out.length()==0) throw new Exception("未能解析开奖号码格式");
                    final String result=out.toString();
                    runOnUiThread(()->webView.evaluateJavascript("onDraws("+JSONObject.quote(result)+")",null));
                } catch(Exception e) {
                    final String msg=e.getMessage()==null?"同步失败":e.getMessage();
                    runOnUiThread(()->webView.evaluateJavascript("onSyncError("+JSONObject.quote(msg)+")",null));
                }
            }).start();
        }
    }
}
