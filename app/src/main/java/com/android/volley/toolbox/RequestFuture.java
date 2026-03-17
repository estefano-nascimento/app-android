package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes9.dex */
public class RequestFuture<T> implements Future<T>, Response.Listener<T>, Response.ErrorListener {
    private T ColorUtils;
    private VolleyError ColorUtilsCompanion;
    private boolean FlutterError = false;
    private Request<?> IsEnabledMessage;

    private RequestFuture() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            if (this.IsEnabledMessage == null) {
                return false;
            }
            if (isDone()) {
                return false;
            }
            this.IsEnabledMessage.cancel();
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        try {
            return FlutterError(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return FlutterError(Long.valueOf(TimeUnit.MILLISECONDS.convert(j, timeUnit)));
    }

    private T FlutterError(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        synchronized (this) {
            if (this.ColorUtilsCompanion != null) {
                throw new ExecutionException(this.ColorUtilsCompanion);
            }
            if (this.FlutterError) {
                return this.ColorUtils;
            }
            if (l == null) {
                while (!isDone()) {
                    wait(0L);
                }
            } else if (l.longValue() > 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long jLongValue = l.longValue() + jUptimeMillis;
                while (!isDone() && jUptimeMillis < jLongValue) {
                    wait(jLongValue - jUptimeMillis);
                    jUptimeMillis = SystemClock.uptimeMillis();
                }
            }
            if (this.ColorUtilsCompanion != null) {
                throw new ExecutionException(this.ColorUtilsCompanion);
            }
            if (!this.FlutterError) {
                throw new TimeoutException();
            }
            return this.ColorUtils;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        Request<?> request = this.IsEnabledMessage;
        if (request == null) {
            return false;
        }
        return request.isCanceled();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.FlutterError     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L11
            com.android.volley.VolleyError r0 = r1.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L11
            boolean r0 = r1.isCancelled()     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L11
            r0 = 0
            goto L12
        L11:
            r0 = 1
        L12:
            monitor-exit(r1)
            return r0
        L14:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.volley.toolbox.RequestFuture.isDone():boolean");
    }

    @Override // com.android.volley.Response.Listener
    public void onResponse(T t) {
        synchronized (this) {
            this.FlutterError = true;
            this.ColorUtils = t;
            notifyAll();
        }
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        synchronized (this) {
            this.ColorUtilsCompanion = volleyError;
            notifyAll();
        }
    }
}
