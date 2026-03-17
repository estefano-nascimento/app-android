package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
    public static final Object FlutterError = new Object();
    final Queue<Object> ColorUtilsCompanion;

    public BlockingObserver(Queue<Object> queue) {
        this.ColorUtilsCompanion = queue;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.IsEnabledMessage(this, disposable);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        this.ColorUtilsCompanion.offer(NotificationLite.IsEnabledMessageCompanion(t));
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.ColorUtilsCompanion.offer(NotificationLite.IsEnabledMessageCompanion(th));
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.ColorUtilsCompanion.offer(NotificationLite.ColorUtils());
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (DisposableHelper.IsEnabledMessage(this)) {
            this.ColorUtilsCompanion.offer(FlutterError);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }
}
