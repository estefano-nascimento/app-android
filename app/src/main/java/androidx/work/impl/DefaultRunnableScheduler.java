package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.core.os.HandlerCompat;
import androidx.work.RunnableScheduler;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultRunnableScheduler implements RunnableScheduler {
    private final Handler ColorUtils = HandlerCompat.IsEnabledMessageCompanion(Looper.getMainLooper());

    @Override // androidx.work.RunnableScheduler
    public final void IsEnabledMessage(long j, Runnable runnable) {
        this.ColorUtils.postDelayed(runnable, j);
    }

    @Override // androidx.work.RunnableScheduler
    public final void ColorUtils(Runnable runnable) {
        this.ColorUtils.removeCallbacks(runnable);
    }
}
