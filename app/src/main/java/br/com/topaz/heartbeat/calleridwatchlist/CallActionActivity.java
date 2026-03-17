package br.com.topaz.heartbeat.calleridwatchlist;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.view.ComponentActivity;
import br.com.topaz.heartbeat.R;
import br.com.topaz.heartbeat.utils.OFDException;

/* JADX INFO: loaded from: classes2.dex */
public class CallActionActivity extends ComponentActivity {
    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        getLifecycle().removeObserver(CallActionActivityObserver.a());
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            getLifecycle().addObserver(CallActionActivityObserver.a());
            if (Build.VERSION.SDK_INT >= 31) {
                getWindow().setHideOverlayWindows(true);
            }
            setContentView(R.layout.activity_call_action);
            WebView webView = (WebView) findViewById(R.id.heartbeat_call_action_webview);
            String stringExtra = getIntent().getStringExtra("HTML_CONTENT");
            if (stringExtra != null) {
                webView.loadData(stringExtra, "text/html; charset=UTF-8", "base64");
            }
        } catch (Exception unused) {
            OFDException.a("281");
            finish();
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }
}
