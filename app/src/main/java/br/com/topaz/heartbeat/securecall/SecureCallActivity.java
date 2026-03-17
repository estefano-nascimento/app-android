package br.com.topaz.heartbeat.securecall;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.view.ComponentActivity;
import androidx.view.OnBackPressedCallback;
import br.com.topaz.f1.i;
import br.com.topaz.heartbeat.R;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.i1.c;
import br.com.topaz.o.h0;
import br.com.topaz.o.q;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class SecureCallActivity extends ComponentActivity {
    private static final String[] i;
    private PreferenceStorage b;
    private Context c;
    private WebView d;
    private int e;
    private final Map<String, String> a = new HashMap();
    private boolean f = false;
    private boolean g = false;
    boolean h = false;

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

    @JavascriptInterface
    public void openLinkAboutDataUsage(String str) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 == 691283) {
            if (arePermissionsGranted()) {
                notifyPermissionGranted();
                this.b.c(false);
                this.e = 1001;
            } else if (this.g) {
                this.g = false;
                this.b.c(true);
                runOnUiThread(new Runnable() { // from class: br.com.topaz.heartbeat.securecall.SecureCallActivity$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.g();
                    }
                });
            }
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            if (Build.VERSION.SDK_INT >= 31) {
                getWindow().setHideOverlayWindows(true);
            }
            setContentView(R.layout.activity_secure_call);
            this.c = getApplicationContext();
            this.e = 1000;
            if (arePermissionsGranted()) {
                this.e = 1002;
            }
            WebView webView = (WebView) findViewById(R.id.heartbeat_secure_call_webview);
            this.d = webView;
            webView.setWebViewClient(new a());
            this.d.addJavascriptInterface(this, "Heartbeat");
            this.d.getSettings().setJavaScriptEnabled(true);
            String stringExtra = getIntent().getStringExtra("HTML_CONTENT");
            if (stringExtra != null) {
                this.d.loadData(stringExtra, "text/html; charset=UTF-8", "base64");
            }
            this.h = c();
            getDispatcher().IsEnabledMessageCompanion(this, new b(true));
        } catch (Exception unused) {
            OFDException.a("282");
            finish();
        }
    }

    @JavascriptInterface
    public void notifyPermissionGranted() {
        runOnUiThread(new Runnable() { // from class: br.com.topaz.heartbeat.securecall.SecureCallActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f();
            }
        });
    }

    @JavascriptInterface
    public boolean isUserDeniedPermissions() {
        return this.h;
    }

    @JavascriptInterface
    public void checkAndRequestPermissions() {
        if (arePermissionsGranted()) {
            return;
        }
        this.f = true;
        if (i()) {
            j();
        } else if (this.h) {
            runOnUiThread(new Runnable() { // from class: br.com.topaz.heartbeat.securecall.SecureCallActivity$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.d();
                }
            });
        } else {
            h();
        }
    }

    @JavascriptInterface
    public boolean arePermissionsGranted() {
        boolean z = ContextCompat.checkSelfPermission(this.c, "android.permission.READ_PHONE_STATE") == 0;
        boolean z2 = ContextCompat.checkSelfPermission(this.c, "android.permission.READ_CALL_LOG") == 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return z && z2 && (ContextCompat.checkSelfPermission(this.c, "android.permission.ANSWER_PHONE_CALLS") == 0);
        }
        return z && z2;
    }

    private void j() {
        new AlertDialog.Builder(this).setTitle(this.a.get("Title")).setMessage(this.a.get("Message")).setPositiveButton(this.a.get("Confirm"), new DialogInterface.OnClickListener() { // from class: br.com.topaz.heartbeat.securecall.SecureCallActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.f$0.a(dialogInterface, i2);
            }
        }).setNegativeButton(this.a.get("Cancel"), new DialogInterface.OnClickListener() { // from class: br.com.topaz.heartbeat.securecall.SecureCallActivity$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    private boolean i() {
        for (String str : i) {
            if (str != null && ActivityCompat.IsEnabledMessage(this, str)) {
                return true;
            }
        }
        return false;
    }

    private void h() {
        ActivityCompat.FlutterError(this, i, 691283);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        this.d.evaluateJavascript("javascript:showManualPermission()", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        this.d.evaluateJavascript("javascript:showPermissionsGranted()", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.d.evaluateJavascript("javascript:getTranslation()", new ValueCallback() { // from class: br.com.topaz.heartbeat.securecall.SecureCallActivity$$ExternalSyntheticLambda0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                this.f$0.a((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.d.evaluateJavascript("javascript:showManualPermission()", null);
    }

    private boolean c() {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.i1.b bVarA = c.a(this.c);
        OFDException oFDException = new OFDException(q.a(this.c));
        h0 h0Var = new h0(this.c, midCryptImpl, bVarA, new i(), oFDException);
        this.b = h0Var;
        return h0Var.U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        runOnUiThread(new Runnable() { // from class: br.com.topaz.heartbeat.securecall.SecureCallActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a.put("Title", jSONObject.getString("Title"));
            this.a.put("Message", jSONObject.getString("Message"));
            this.a.put("Confirm", jSONObject.getString("Confirm"));
            this.a.put("Cancel", jSONObject.getString("Cancel"));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i2) {
        this.g = true;
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f && !arePermissionsGranted()) {
            this.e = 2000;
        }
        Intent intent = new Intent();
        intent.putExtra("STATUS_CODE", this.e);
        setResult(-1, intent);
        finish();
    }

    static {
        String[] strArr = new String[3];
        strArr[0] = "android.permission.READ_PHONE_STATE";
        strArr[1] = "android.permission.READ_CALL_LOG";
        strArr[2] = Build.VERSION.SDK_INT >= 26 ? "android.permission.ANSWER_PHONE_CALLS" : null;
        i = strArr;
    }

    class a extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            SecureCallActivity.this.b();
        }

        a() {
        }
    }

    class b extends OnBackPressedCallback {
        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackPressed() {
            SecureCallActivity.this.a();
        }

        b(boolean z) {
            super(z);
        }
    }
}
