package io.reactivex.internal.observers;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class FutureSingleObserver<T> extends CountDownLatch implements SingleObserver<T>, Future<T>, Disposable {
    Throwable FlutterError;
    T IsEnabledMessage;
    final AtomicReference<Disposable> IsEnabledMessageCompanion;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    public FutureSingleObserver() {
        super(1);
        this.IsEnabledMessageCompanion = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Disposable disposable;
        do {
            disposable = this.IsEnabledMessageCompanion.get();
            if (disposable == this || disposable == DisposableHelper.DISPOSED) {
                return false;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, disposable, DisposableHelper.DISPOSED));
        if (disposable != null) {
            disposable.dispose();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return DisposableHelper.FlutterError(this.IsEnabledMessageCompanion.get());
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    public final T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            BlockingHelper.IsEnabledMessageCompanion();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.FlutterError;
        if (th == null) {
            return this.IsEnabledMessage;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public final T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (getCount() != 0) {
            BlockingHelper.IsEnabledMessageCompanion();
            if (!await(j, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.ColorUtilsCompanion(j, timeUnit));
            }
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.FlutterError;
        if (th == null) {
            return this.IsEnabledMessage;
        }
        throw new ExecutionException(th);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion, disposable);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t) {
        Disposable disposable = this.IsEnabledMessageCompanion.get();
        if (disposable == DisposableHelper.DISPOSED) {
            return;
        }
        this.IsEnabledMessage = t;
        PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, disposable, this);
        countDown();
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        Disposable disposable;
        do {
            disposable = this.IsEnabledMessageCompanion.get();
            if (disposable == DisposableHelper.DISPOSED) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.FlutterError = th;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, disposable, this));
        countDown();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return isDone();
    }
}
