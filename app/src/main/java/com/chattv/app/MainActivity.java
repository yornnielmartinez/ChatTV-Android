package com.chattv.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

public class MainActivity extends Activity {
    private WebView webView;
    private String mode = "TV";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        buildInterface();
        if (state == null) webView.loadUrl("https://discord.com/login");
        else webView.restoreState(state);
    }

    private void buildInterface() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF17191F);

        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setPadding(8, 4, 8, 4);
        toolbar.setOrientation(LinearLayout.HORIZONTAL);
        addMode(toolbar, "TV");
        addMode(toolbar, "Móvil");
        addMode(toolbar, "PC");

        webView = new WebView(this);
        webView.setFocusable(true);
        webView.setFocusableInTouchMode(true);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());
        root.addView(toolbar, new LinearLayout.LayoutParams(-1, -2));
        root.addView(webView, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
        applyMode("TV");
    }

    private void addMode(LinearLayout bar, String label) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);
        button.setOnClickListener(v -> applyMode(label));
        bar.addView(button, new LinearLayout.LayoutParams(0, -2, 1));
    }

    private void applyMode(String selected) {
        mode = selected;
        WebSettings s = webView.getSettings();
        s.setUseWideViewPort(true);
        if ("PC".equals(selected)) {
            s.setLoadWithOverviewMode(false);
            s.setTextZoom(100);
            s.setUserAgentString("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        } else {
            s.setLoadWithOverviewMode(true);
            s.setTextZoom("TV".equals(selected) ? 115 : 100);
            s.setUserAgentString(null);
        }
        webView.reload();
        Toast.makeText(this, "Modo " + selected, Toast.LENGTH_SHORT).show();
    }

    @Override protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        if (webView != null) webView.saveState(out);
    }

    @Override public boolean dispatchKeyEvent(KeyEvent event) {
        return super.dispatchKeyEvent(event);
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
