package com.chattv.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private WebView webView;
    private TextView loadingText;
    private String mode = "Móvil";

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        buildInterface();

        if (state == null || webView.restoreState(state) == null) {
            webView.loadUrl("https://discord.com/login");
        }
    }

    private void buildInterface() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF17191F);

        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setGravity(android.view.Gravity.CENTER_VERTICAL);
        toolbar.setPadding(dp(12), dp(4), dp(8), dp(4));
        toolbar.setBackgroundColor(0xFF20232B);

        TextView title = new TextView(this);
        title.setText("chat TV");
        title.setTextColor(0xFFFFFFFF);
        title.setTextSize(18);
        title.setCompoundDrawablePadding(dp(8));
        title.setCompoundDrawablesWithIntrinsicBounds(
            getDrawable(R.drawable.ic_launcher), null, null, null
        );
        toolbar.addView(title, new LinearLayout.LayoutParams(0, dp(48), 1));

        ImageButton menuButton = new ImageButton(this);
        menuButton.setImageResource(android.R.drawable.ic_menu_more);
        menuButton.setContentDescription("Más opciones");
        menuButton.setBackgroundColor(0x00000000);
        menuButton.setColorFilter(0xFFFFFFFF);
        menuButton.setPadding(dp(10), dp(10), dp(10), dp(10));
        menuButton.setOnClickListener(this::showOptions);
        toolbar.addView(menuButton, new LinearLayout.LayoutParams(dp(52), dp(48)));

        webView = new WebView(this);
        webView.setFocusable(true);
        webView.setFocusableInTouchMode(true);
        webView.setLayerType(View.LAYER_TYPE_HARDWARE, null);

        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(webView, true);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                loadingText.setVisibility(View.VISIBLE);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                loadingText.setVisibility(View.GONE);
            }
        });
        webView.setWebChromeClient(new WebChromeClient());

        loadingText = new TextView(this);
        loadingText.setText("Cargando Discord…");
        loadingText.setTextColor(0xFFB9BBC6);
        loadingText.setTextSize(14);
        loadingText.setGravity(android.view.Gravity.CENTER);
        loadingText.setBackgroundColor(0xFF17191F);
        loadingText.setVisibility(View.VISIBLE);

        root.addView(toolbar, new LinearLayout.LayoutParams(-1, -2));
        root.addView(loadingText, new LinearLayout.LayoutParams(-1, dp(36)));
        root.addView(webView, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
    }

    private void showOptions(View anchor) {
        PopupMenu menu = new PopupMenu(this, anchor);
        menu.getMenu().add("Modo PC");
        menu.getMenu().add("Modo móvil");
        menu.getMenu().add("Zoom +");
        menu.getMenu().add("Zoom −");
        menu.getMenu().add("Restablecer zoom");
        menu.setOnMenuItemClickListener(item -> {
            String choice = item.getTitle().toString();
            switch (choice) {
                case "Modo PC":
                    changeMode("PC");
                    return true;
                case "Modo móvil":
                    changeMode("Móvil");
                    return true;
                case "Zoom +":
                    webView.zoomBy(1.15f);
                    return true;
                case "Zoom −":
                    webView.zoomBy(0.87f);
                    return true;
                case "Restablecer zoom":
                    webView.zoomBy(1.0f);
                    webView.getSettings().setTextZoom(100);
                    Toast.makeText(this, "Zoom restablecido", Toast.LENGTH_SHORT).show();
                    return true;
                default:
                    return false;
            }
        });
        menu.show();
    }

    private void changeMode(String selected) {
        if (selected.equals(mode)) return;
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
            settings.setTextZoom(100);
            settings.setUserAgentString(null);
        }
        // Reload only when changing the user-agent so Discord switches its layout.
        webView.reload();
        Toast.makeText(this, "Modo " + selected, Toast.LENGTH_SHORT).show();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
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
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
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
