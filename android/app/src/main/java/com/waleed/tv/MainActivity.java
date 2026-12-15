package com.waleed.tv;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle state) {
 super.onCreate(state);
 web = new WebView(this);
 web.getSettings().setJavaScriptEnabled(true);
 web.getSettings().setDomStorageEnabled(true);
 web.getSettings().setAllowFileAccess(false);
 web.getSettings().setAllowContentAccess(false);
 web.setWebViewClient(new WebViewClient());
 setContentView(web);
 web.requestFocus();
 web.loadUrl("https://ra141612-cmyk.github.io/Waleed/");
 }
 @Override public void onBackPressed() { if(web.canGoBack()) web.goBack(); else super.onBackPressed(); }
}
