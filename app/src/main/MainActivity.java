package com.proai.rusthelper;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.parseColor("#080706"));
        setContentView(root);

        try {
            webView = new WebView(getApplicationContext());
            webView.setLayoutParams(new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            ));
            webView.setBackgroundColor(Color.parseColor("#080706"));

            WebSettings ws = webView.getSettings();
            ws.setJavaScriptEnabled(true);
            ws.setDomStorageEnabled(true);
            webView.setWebViewClient(new WebViewClient());

            InputStream is = getAssets().open("index.html");
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();
            String html = new String(buffer, StandardCharsets.UTF_8);

            root.addView(webView);
            webView.loadDataWithBaseURL("https://localhost/", html, "text/html", "UTF-8", null);
        } catch (Throwable t) {
            TextView tv = new TextView(this);
            tv.setTextColor(Color.YELLOW);
            tv.setTextSize(16f);
            tv.setPadding(40, 80, 40, 40);
            tv.setText("Crash log:\n" + t.toString());
            root.addView(tv);
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
