package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes9.dex */
public class RequestFutureTarget<R> implements FutureTarget<R>, RequestListener<R> {
    private static final Waiter FlutterError = new Waiter();
    private final int ColorUtils;
    private GlideException ColorUtilsCompanion;
    private final boolean IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private Request Messages_gKt;
    private R ToggleMessage;
    private final Waiter ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private boolean WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void ColorUtils() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtils(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtils(SizeReadyCallback sizeReadyCallback) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void FlutterError() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void IsEnabledMessage() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.IsEnabledMessageCompanion = true;
            Waiter.IsEnabledMessage(this);
            Request request = null;
            if (z) {
                Request request2 = this.Messages_gKt;
                this.Messages_gKt = null;
                request = request2;
            }
            if (request != null) {
                request.ColorUtils();
            }
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        boolean z;
        synchronized (this) {
            z = this.IsEnabledMessageCompanion;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto Lf
            boolean r0 = r1.WakelockPlusApi     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto Lf
            boolean r0 = r1.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto Lf
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            monitor-exit(r1)
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.RequestFutureTarget.isDone():boolean");
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return IsEnabledMessageCompanion((Long) null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    public R get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return IsEnabledMessageCompanion(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(SizeReadyCallback sizeReadyCallback) {
        sizeReadyCallback.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ColorUtils);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void IsEnabledMessageCompanion(Request request) {
        synchronized (this) {
            this.Messages_gKt = request;
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public final Request ColorUtilsCompanion() {
        Request request;
        synchronized (this) {
            request = this.Messages_gKt;
        }
        return request;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void IsEnabledMessage(Drawable drawable) {
        synchronized (this) {
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(R r, Transition<? super R> transition) {
        synchronized (this) {
        }
    }

    private R IsEnabledMessageCompanion(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        synchronized (this) {
            if (this.IsEnabledMessage && !isDone()) {
                Util.FlutterError();
            }
            if (this.IsEnabledMessageCompanion) {
                throw new CancellationException();
            }
            if (this.WakelockPlusApiCompanion) {
                throw new ExecutionException(this.ColorUtilsCompanion);
            }
            if (this.WakelockPlusApi) {
                return this.ToggleMessage;
            }
            if (l == null) {
                Waiter.ColorUtilsCompanion(this, 0L);
            } else if (l.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    Waiter.ColorUtilsCompanion(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.WakelockPlusApiCompanion) {
                throw new ExecutionException(this.ColorUtilsCompanion);
            }
            if (this.IsEnabledMessageCompanion) {
                throw new CancellationException();
            }
            if (!this.WakelockPlusApi) {
                throw new TimeoutException();
            }
            return this.ToggleMessage;
        }
    }

    @Override // com.bumptech.glide.request.RequestListener
    public boolean onLoadFailed(GlideException glideException, Object obj, Target<R> target, boolean z) {
        synchronized (this) {
            this.WakelockPlusApiCompanion = true;
            this.ColorUtilsCompanion = glideException;
            Waiter.IsEnabledMessage(this);
        }
        return false;
    }

    @Override // com.bumptech.glide.request.RequestListener
    public boolean onResourceReady(R r, Object obj, Target<R> target, DataSource dataSource, boolean z) {
        synchronized (this) {
            this.WakelockPlusApi = true;
            this.ToggleMessage = r;
            Waiter.IsEnabledMessage(this);
        }
        return false;
    }

    static class Waiter {
        Waiter() {
        }

        static void ColorUtilsCompanion(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }

        static void IsEnabledMessage(Object obj) {
            obj.notifyAll();
        }
    }
}
