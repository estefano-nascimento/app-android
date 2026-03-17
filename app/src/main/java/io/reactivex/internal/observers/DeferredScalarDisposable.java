package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    protected final Observer<? super T> ColorUtilsCompanion;
    protected T FlutterError;

    public DeferredScalarDisposable(Observer<? super T> observer) {
        this.ColorUtilsCompanion = observer;
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    public final int ColorUtilsCompanion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final void IsEnabledMessageCompanion(T t) {
        int i = get();
        if ((i & 54) != 0) {
            return;
        }
        Observer<? super T> observer = this.ColorUtilsCompanion;
        if (i == 8) {
            this.FlutterError = t;
            lazySet(16);
            observer.onNext(null);
        } else {
            lazySet(2);
            observer.onNext(t);
        }
        if (get() != 4) {
            observer.onComplete();
        }
    }

    public final void ColorUtilsCompanion(Throwable th) {
        if ((get() & 54) != 0) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        } else {
            lazySet(2);
            this.ColorUtilsCompanion.onError(th);
        }
    }

    public final void ColorUtilsCompanion() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.ColorUtilsCompanion.onComplete();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t = this.FlutterError;
        this.FlutterError = null;
        lazySet(32);
        return t;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
        lazySet(32);
        this.FlutterError = null;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        set(4);
        this.FlutterError = null;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return get() == 4;
    }
}
