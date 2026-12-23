package com.chattv.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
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

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);

        buildInterface();

        if (state == null) {
            webView.loadUrl("https://discord.com/login");
        } else {
            if (webView.restoreState(state) == null) {
                webView.loadUrl("https://discord.com/login");
            }
        }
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

        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(webView, true);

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
        WebSettings settings = webView.getSettings();
        settings.setUseWideViewPort(true);

        if ("PC".equals(selected)) {
            settings.setLoadWithOverviewMode(false);
            settings.setTextZoom(100);
            settings.setUserAgentString(
                "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 " +
                "(KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
            );
        } else {
            settings.setLoadWithOverviewMode(true);
            settings.setTextZoom("TV".equals(selected) ? 115 : 100);
            settings.setUserAgentString(null);
        }

        // Keep the current page and session; don't reload when changing display mode.
        webView.requestLayout();
        Toast.makeText(this, "Modo " + selected, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        if (webView != null) webView.onPause();
        CookieManager.getInstance().flush();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (webView != null) webView.onResume();
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        if (webView != null) webView.saveState(out);
        super.onSaveInstanceState(out);
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (webView != null && webView.dispatchKeyEvent(event)) return true;
        return super.dispatchKeyEvent(event);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        CookieManager.getInstance().flush();
        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
