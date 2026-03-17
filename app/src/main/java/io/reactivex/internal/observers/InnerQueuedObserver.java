package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.util.QueueDrainHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
    int ColorUtils;
    final InnerQueuedObserverSupport<T> ColorUtilsCompanion;
    public volatile boolean FlutterError;
    public SimpleQueue<T> IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public InnerQueuedObserver(InnerQueuedObserverSupport<T> innerQueuedObserverSupport, int i) {
        this.ColorUtilsCompanion = innerQueuedObserverSupport;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.IsEnabledMessage(this, disposable)) {
            if (disposable instanceof QueueDisposable) {
                QueueDisposable queueDisposable = (QueueDisposable) disposable;
                int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(3);
                if (iColorUtilsCompanion == 1) {
                    this.ColorUtils = iColorUtilsCompanion;
                    this.IsEnabledMessage = queueDisposable;
                    this.FlutterError = true;
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion(this);
                    return;
                }
                if (iColorUtilsCompanion == 2) {
                    this.ColorUtils = iColorUtilsCompanion;
                    this.IsEnabledMessage = queueDisposable;
                    return;
                }
            }
            this.IsEnabledMessage = QueueDrainHelper.IsEnabledMessage(-this.IsEnabledMessageCompanion);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        if (this.ColorUtils == 0) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(this, t);
        } else {
            this.ColorUtilsCompanion.IsEnabledMessage();
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(this, th);
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.IsEnabledMessage(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return DisposableHelper.FlutterError(get());
    }
}
