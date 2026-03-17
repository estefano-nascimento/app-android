package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObserverResourceWrapper<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
    final Observer<? super T> ColorUtilsCompanion;
    final AtomicReference<Disposable> IsEnabledMessageCompanion = new AtomicReference<>();

    public ObserverResourceWrapper(Observer<? super T> observer) {
        this.ColorUtilsCompanion = observer;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion, disposable)) {
            this.ColorUtilsCompanion.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        this.ColorUtilsCompanion.onNext(t);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        dispose();
        this.ColorUtilsCompanion.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        dispose();
        this.ColorUtilsCompanion.onComplete();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
        DisposableHelper.IsEnabledMessage(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.IsEnabledMessageCompanion.get() == DisposableHelper.DISPOSED;
    }
}
