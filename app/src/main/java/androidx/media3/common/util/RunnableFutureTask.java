package androidx.media3.common.util;

import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class RunnableFutureTask<R, E extends Exception> implements RunnableFuture<R> {
    private boolean ColorUtils;
    private Exception ColorUtilsCompanion;
    private Thread ToggleMessageCompanion;
    private R WakelockPlusApi;
    public final ConditionVariable IsEnabledMessageCompanion = new ConditionVariable();
    public final ConditionVariable FlutterError = new ConditionVariable();
    private final Object IsEnabledMessage = new Object();

    protected void IsEnabledMessage() {
    }

    protected abstract R IsEnabledMessageCompanion() throws Exception;

    @Override // java.util.concurrent.Future
    public final R get() throws ExecutionException, InterruptedException {
        ConditionVariable conditionVariable = this.FlutterError;
        synchronized (conditionVariable) {
            while (!conditionVariable.ColorUtilsCompanion) {
                conditionVariable.wait();
            }
        }
        return FlutterError();
    }

    @Override // java.util.concurrent.Future
    public final R get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!this.FlutterError.IsEnabledMessage(TimeUnit.MILLISECONDS.convert(j, timeUnit))) {
            throw new TimeoutException();
        }
        return FlutterError();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this.IsEnabledMessage) {
            if (!this.ColorUtils && !this.FlutterError.ColorUtils()) {
                this.ColorUtils = true;
                IsEnabledMessage();
                Thread thread = this.ToggleMessageCompanion;
                if (thread == null) {
                    this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                    this.FlutterError.IsEnabledMessageCompanion();
                } else if (z) {
                    thread.interrupt();
                }
                return true;
            }
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.FlutterError.ColorUtils();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.IsEnabledMessage) {
            if (this.ColorUtils) {
                return;
            }
            this.ToggleMessageCompanion = Thread.currentThread();
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            try {
                try {
                    this.WakelockPlusApi = IsEnabledMessageCompanion();
                    synchronized (this.IsEnabledMessage) {
                        this.FlutterError.IsEnabledMessageCompanion();
                        this.ToggleMessageCompanion = null;
                        Thread.interrupted();
                    }
                } catch (Exception e) {
                    this.ColorUtilsCompanion = e;
                    synchronized (this.IsEnabledMessage) {
                        this.FlutterError.IsEnabledMessageCompanion();
                        this.ToggleMessageCompanion = null;
                        Thread.interrupted();
                    }
                }
            } catch (Throwable th) {
                synchronized (this.IsEnabledMessage) {
                    this.FlutterError.IsEnabledMessageCompanion();
                    this.ToggleMessageCompanion = null;
                    Thread.interrupted();
                    throw th;
                }
            }
        }
    }

    private R FlutterError() throws ExecutionException {
        if (this.ColorUtils) {
            throw new CancellationException();
        }
        if (this.ColorUtilsCompanion == null) {
            return this.WakelockPlusApi;
        }
        throw new ExecutionException(this.ColorUtilsCompanion);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.ColorUtils;
    }
}
