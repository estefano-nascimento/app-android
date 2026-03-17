package com.facetec.sdk;

import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
abstract class au extends Fragment {
    au() {
    }

    final class b implements Runnable {
        private final Runnable a;

        b(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Activity activity;
            au auVar = au.this;
            if (auVar == null || !auVar.isAdded() || (activity = auVar.getActivity()) == null || activity.isFinishing()) {
                return;
            }
            this.a.run();
        }
    }

    final void e(Runnable runnable) {
        if (getActivity() == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new b(runnable));
    }

    final void d(Runnable runnable, long j) {
        a(new b(runnable), j);
    }

    static void a(b bVar, long j) {
        new Handler(Looper.getMainLooper()).postDelayed(bVar, j);
    }

    final void a(Runnable runnable, long j) {
        new Handler().postDelayed(new b(runnable), j);
    }

    final boolean c() {
        return isAdded() && !isRemoving();
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
