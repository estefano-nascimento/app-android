package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public abstract class DisposableObserver<T> implements Observer<T>, Disposable {
    final AtomicReference<Disposable> ToggleMessage = new AtomicReference<>();

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        EndConsumerHelper.FlutterError(this.ToggleMessage, disposable, getClass());
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.ToggleMessage.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.IsEnabledMessage(this.ToggleMessage);
    }
}
