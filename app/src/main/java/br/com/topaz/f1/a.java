package br.com.topaz.f1;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Application.ActivityLifecycleCallbacks {
    private static a j;
    private final Context a;
    private InterfaceC0102a d;
    private long f;
    HandlerThread g;
    private boolean b = true;
    private boolean c = false;
    private int e = 1;
    private Handler h = null;
    private final Runnable i = new Runnable() { // from class: br.com.topaz.f1.a$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.a();
        }
    };

    /* JADX INFO: renamed from: br.com.topaz.f1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0102a {
        void a();

        void b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int iMax = Math.max(0, this.e - 1);
        this.e = iMax;
        if (iMax == 0) {
            this.h.postDelayed(this.i, this.f);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int iMax = Math.max(0, this.e + 1);
        this.e = iMax;
        if (this.b || iMax <= 0) {
            return;
        }
        this.b = true;
        if (this.d != null) {
            c();
            this.h.post(new Runnable() { // from class: br.com.topaz.f1.a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b();
                }
            });
        }
    }

    public void e() {
        if (this.c) {
            try {
                ((Application) this.a).unregisterActivityLifecycleCallbacks(this);
            } catch (Exception unused) {
            }
            this.c = false;
        }
        this.d = null;
    }

    public void a(InterfaceC0102a interfaceC0102a) {
        this.d = interfaceC0102a;
        if (this.c) {
            return;
        }
        ((Application) this.a).registerActivityLifecycleCallbacks(this);
        this.c = true;
    }

    public void a(long j2) {
        this.f = j2;
    }

    private void d() {
        this.g.quitSafely();
        this.g = null;
        this.h = null;
    }

    private void c() {
        HandlerThread handlerThread = new HandlerThread("LifecycleThread");
        this.g = handlerThread;
        handlerThread.start();
        this.h = new Handler(this.g.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.d.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        if (this.e == 0 && this.b) {
            this.b = false;
            if (this.d != null) {
                d();
                this.d.b();
            }
        }
    }

    public static a a(Context context) {
        if (j == null) {
            j = new a(context);
        }
        return j;
    }

    private a(Context context) {
        this.a = context.getApplicationContext();
        c();
    }
}
