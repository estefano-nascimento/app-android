package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BasicFuseableObserver<T, R> implements Observer<T>, QueueDisposable<R> {
    protected final Observer<? super R> ColorUtils;
    protected int ColorUtilsCompanion;
    protected QueueDisposable<T> FlutterError;
    protected boolean IsEnabledMessage;
    protected Disposable IsEnabledMessageCompanion;

    public BasicFuseableObserver(Observer<? super R> observer) {
        this.ColorUtils = observer;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
            this.IsEnabledMessageCompanion = disposable;
            if (disposable instanceof QueueDisposable) {
                this.FlutterError = (QueueDisposable) disposable;
            }
            this.ColorUtils.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (this.IsEnabledMessage) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        } else {
            this.IsEnabledMessage = true;
            this.ColorUtils.onError(th);
        }
    }

    protected final void ColorUtilsCompanion(Throwable th) {
        Exceptions.ColorUtils(th);
        this.IsEnabledMessageCompanion.dispose();
        onError(th);
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (this.IsEnabledMessage) {
            return;
        }
        this.IsEnabledMessage = true;
        this.ColorUtils.onComplete();
    }

    protected final int IsEnabledMessageCompanion(int i) {
        QueueDisposable<T> queueDisposable = this.FlutterError;
        if (queueDisposable == null || (i & 4) != 0) {
            return 0;
        }
        int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(i);
        if (iColorUtilsCompanion != 0) {
            this.ColorUtilsCompanion = iColorUtilsCompanion;
        }
        return iColorUtilsCompanion;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.IsEnabledMessageCompanion.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.IsEnabledMessageCompanion.isDisposed();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.FlutterError.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        this.FlutterError.clear();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
