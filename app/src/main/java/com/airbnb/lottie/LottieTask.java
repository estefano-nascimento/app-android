package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import com.airbnb.lottie.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes4.dex */
public class LottieTask<T> {
    public static Executor IsEnabledMessage = Executors.newCachedThreadPool();
    private final Set<LottieListener<Throwable>> ColorUtils;
    private volatile LottieResult<T> ColorUtilsCompanion;
    private final Set<LottieListener<T>> FlutterError;
    private final Handler IsEnabledMessageCompanion;

    static /* synthetic */ void FlutterError(LottieTask lottieTask, LottieResult lottieResult) {
        if (lottieTask.ColorUtilsCompanion != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        lottieTask.ColorUtilsCompanion = lottieResult;
        lottieTask.IsEnabledMessageCompanion.post(new Runnable() { // from class: com.airbnb.lottie.LottieTask.1
            @Override // java.lang.Runnable
            public void run() {
                if (LottieTask.this.ColorUtilsCompanion == null) {
                    return;
                }
                LottieResult lottieResult2 = LottieTask.this.ColorUtilsCompanion;
                if (lottieResult2.IsEnabledMessageCompanion != 0) {
                    LottieTask.FlutterError(LottieTask.this, lottieResult2.IsEnabledMessageCompanion);
                } else {
                    LottieTask.IsEnabledMessageCompanion(LottieTask.this, lottieResult2.ColorUtilsCompanion);
                }
            }
        });
    }

    static /* synthetic */ void FlutterError(LottieTask lottieTask, Object obj) {
        synchronized (lottieTask) {
            Iterator it = new ArrayList(lottieTask.FlutterError).iterator();
            while (it.hasNext()) {
                ((LottieListener) it.next()).IsEnabledMessageCompanion(obj);
            }
        }
    }

    static /* synthetic */ void IsEnabledMessageCompanion(LottieTask lottieTask, Throwable th) {
        synchronized (lottieTask) {
            ArrayList arrayList = new ArrayList(lottieTask.ColorUtils);
            if (arrayList.isEmpty()) {
                Logger.FlutterError("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((LottieListener) it.next()).IsEnabledMessageCompanion(th);
            }
        }
    }

    public LottieTask(Callable<LottieResult<T>> callable) {
        this(callable, (byte) 0);
    }

    private LottieTask(Callable<LottieResult<T>> callable, byte b) {
        this.FlutterError = new LinkedHashSet(1);
        this.ColorUtils = new LinkedHashSet(1);
        this.IsEnabledMessageCompanion = new Handler(Looper.getMainLooper());
        this.ColorUtilsCompanion = null;
        IsEnabledMessage.execute(new LottieFutureTask(callable));
    }

    public final LottieTask<T> IsEnabledMessageCompanion(LottieListener<T> lottieListener) {
        synchronized (this) {
            this.FlutterError.remove(lottieListener);
        }
        return this;
    }

    public final LottieTask<T> FlutterError(LottieListener<Throwable> lottieListener) {
        synchronized (this) {
            this.ColorUtils.remove(lottieListener);
        }
        return this;
    }

    class LottieFutureTask extends FutureTask<LottieResult<T>> {
        LottieFutureTask(Callable<LottieResult<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                LottieTask.FlutterError(LottieTask.this, (LottieResult) get());
            } catch (InterruptedException | ExecutionException e) {
                LottieTask.FlutterError(LottieTask.this, new LottieResult(e));
            }
        }
    }

    public final LottieTask<T> ColorUtils(LottieListener<Throwable> lottieListener) {
        synchronized (this) {
            if (this.ColorUtilsCompanion != null && this.ColorUtilsCompanion.ColorUtilsCompanion != null) {
                lottieListener.IsEnabledMessageCompanion(this.ColorUtilsCompanion.ColorUtilsCompanion);
            }
            this.ColorUtils.add(lottieListener);
        }
        return this;
    }

    public final LottieTask<T> ColorUtilsCompanion(LottieListener<T> lottieListener) {
        synchronized (this) {
            if (this.ColorUtilsCompanion != null && this.ColorUtilsCompanion.IsEnabledMessageCompanion != null) {
                lottieListener.IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessageCompanion);
            }
            this.FlutterError.add(lottieListener);
        }
        return this;
    }
}
