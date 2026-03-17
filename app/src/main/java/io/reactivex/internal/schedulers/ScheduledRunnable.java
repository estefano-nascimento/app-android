package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes5.dex */
public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Disposable {
    final Runnable ColorUtilsCompanion;
    static final Object ColorUtils = new Object();
    static final Object IsEnabledMessageCompanion = new Object();
    static final Object IsEnabledMessage = new Object();
    static final Object FlutterError = new Object();

    public ScheduledRunnable(Runnable runnable, DisposableContainer disposableContainer) {
        super(3);
        this.ColorUtilsCompanion = runnable;
        lazySet(0, disposableContainer);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3;
        boolean zCompareAndSet;
        Object obj4;
        lazySet(2, Thread.currentThread());
        try {
            this.ColorUtilsCompanion.run();
        } finally {
            try {
            } catch (Throwable th) {
                do {
                    if (obj == obj2) {
                        break;
                    } else if (obj == obj3) {
                        break;
                    }
                } while (!zCompareAndSet);
            }
        }
        lazySet(2, null);
        Object obj5 = get(0);
        if (obj5 != ColorUtils && compareAndSet(0, obj5, FlutterError) && obj5 != null) {
            ((DisposableContainer) obj5).IsEnabledMessageCompanion(this);
        }
        do {
            obj4 = get(1);
            if (obj4 == IsEnabledMessageCompanion || obj4 == IsEnabledMessage) {
                return;
            }
        } while (!compareAndSet(1, obj4, FlutterError));
    }

    public final void ColorUtils(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == FlutterError) {
                return;
            }
            if (obj == IsEnabledMessageCompanion) {
                future.cancel(false);
                return;
            } else if (obj == IsEnabledMessage) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == FlutterError || obj5 == (obj3 = IsEnabledMessageCompanion) || obj5 == (obj4 = IsEnabledMessage)) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (z) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 != null) {
                    ((Future) obj5).cancel(z);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == FlutterError || obj == (obj2 = ColorUtils) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((DisposableContainer) obj).IsEnabledMessageCompanion(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        Object obj = get(0);
        return obj == ColorUtils || obj == FlutterError;
    }
}
