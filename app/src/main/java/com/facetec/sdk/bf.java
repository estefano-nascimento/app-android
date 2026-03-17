package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
abstract class bf extends Activity {
    cn a;
    Handler b;
    View c;
    RelativeLayout d;
    private final AtomicBoolean e = new AtomicBoolean(false);

    enum e {
        NOT_GRANTED,
        DENIED_ALWAYS,
        GRANTED
    }

    abstract void b(String str);

    abstract void c();

    abstract void d(String str);

    abstract void e();

    abstract void e(boolean z);

    abstract void f();

    abstract void g();

    abstract void h();

    abstract void i();

    abstract void j();

    abstract void k();

    abstract void l();

    abstract void m();

    abstract void n();

    abstract void o();

    abstract void p();

    abstract void q();

    abstract void t();

    bf() {
    }

    @Override // android.app.Activity
    protected void onResume() {
        try {
            super.onResume();
            ai.e(true);
            this.b.postDelayed(new Runnable() { // from class: com.facetec.sdk.bf$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.u();
                }
            }, 1000L);
        } catch (Throwable th) {
            t.c(this, c.ON_RESUME_ERROR, "Error detected in onResume(). Ending the session.", th);
            d(as.v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        if (hasWindowFocus()) {
            return;
        }
        t.c(this, c.FACETEC_SDK_ACTIVITY_CONTEXT_SWITCH_TRIGGERED, (String) null, (Throwable) null);
        s();
    }

    private void s() {
        synchronized (this) {
            if (!b() && !isFinishing()) {
                e(false);
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (bj.c(configuration)) {
            t();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(null);
        }
    }

    protected final void d() {
        ActivityCompat.FlutterError(this, new String[]{"android.permission.CAMERA"}, 0);
        c(true);
    }

    protected final e a() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            if (bj.g(this).getBoolean("cameraPermissionsShown", false) && !ActivityCompat.IsEnabledMessage(this, "android.permission.CAMERA")) {
                return e.DENIED_ALWAYS;
            }
            return e.NOT_GRANTED;
        }
        return e.GRANTED;
    }

    final boolean b() {
        return this.e.get();
    }

    final void c(boolean z) {
        this.e.set(z);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
