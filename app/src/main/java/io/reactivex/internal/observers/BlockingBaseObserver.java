package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes11.dex */
public abstract class BlockingBaseObserver<T> extends CountDownLatch implements Observer<T>, Disposable {
    Throwable ColorUtils;
    volatile boolean ColorUtilsCompanion;
    Disposable FlutterError;
    T IsEnabledMessageCompanion;

    public BlockingBaseObserver() {
        super(1);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.FlutterError = disposable;
        if (this.ColorUtilsCompanion) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        countDown();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.ColorUtilsCompanion = true;
        Disposable disposable = this.FlutterError;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final T ColorUtilsCompanion() {
        if (getCount() != 0) {
            try {
                BlockingHelper.IsEnabledMessageCompanion();
                await();
            } catch (InterruptedException e) {
                dispose();
                throw ExceptionHelper.ColorUtilsCompanion(e);
            }
        }
        Throwable th = this.ColorUtils;
        if (th == null) {
            return this.IsEnabledMessageCompanion;
        }
        throw ExceptionHelper.ColorUtilsCompanion(th);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.ColorUtilsCompanion;
    }
}
