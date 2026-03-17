package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.EndConsumerHelper;

/* JADX INFO: loaded from: classes11.dex */
public abstract class DefaultObserver<T> implements Observer<T> {
    private Disposable IsEnabledMessage;

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (EndConsumerHelper.ColorUtils(this.IsEnabledMessage, disposable, getClass())) {
            this.IsEnabledMessage = disposable;
        }
    }
}
