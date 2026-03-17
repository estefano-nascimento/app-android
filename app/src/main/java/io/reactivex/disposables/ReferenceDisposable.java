package io.reactivex.disposables;

import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
abstract class ReferenceDisposable<T> extends AtomicReference<T> implements Disposable {
    protected abstract void IsEnabledMessage(T t);

    ReferenceDisposable(T t) {
        super(ObjectHelper.ColorUtils((Object) t, "value is null"));
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        IsEnabledMessage(andSet);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return get() == null;
    }
}
