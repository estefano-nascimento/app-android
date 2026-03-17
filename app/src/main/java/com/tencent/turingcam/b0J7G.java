package com.tencent.turingcam;

import android.app.Activity;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class b0J7G {
    public static final WeakHashMap<Activity, Object> a = new WeakHashMap<>();
    public static final AtomicReference<spXPg> b = new AtomicReference<>(null);

    public static class spXPg extends CEO0r implements eh5ma, Xjpd8 {
        public final AtomicBoolean a = new AtomicBoolean(false);
        public final p0hgx b;

        public spXPg(p0hgx p0hgxVar) {
            this.b = p0hgxVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            this.a.set(true);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Window window;
            if (activity != null && (window = activity.getWindow()) != null) {
                String name = activity.getClass().getName();
                try {
                    WeakHashMap<Activity, Object> weakHashMap = b0J7G.a;
                    if (!weakHashMap.containsKey(activity)) {
                        weakHashMap.put(activity, null);
                        Window.Callback callback = window.getCallback();
                        if (callback != null && !(callback instanceof a2zkO)) {
                            window.setCallback(new a2zkO(callback, name, this));
                        }
                        ViewTreeObserver viewTreeObserver = window.getDecorView().getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            viewTreeObserver.addOnPreDrawListener(new QGmZm(window, this, name));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            this.a.set(false);
        }
    }
}
