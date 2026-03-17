package io.reactivex.internal.observers;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class FutureObserver<T> extends CountDownLatch implements Observer<T>, Future<T>, Disposable {
    final AtomicReference<Disposable> ColorUtils;
    Throwable ColorUtilsCompanion;
    T FlutterError;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    public FutureObserver() {
        super(1);
        this.ColorUtils = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Disposable disposable;
        do {
            disposable = this.ColorUtils.get();
            if (disposable == this || disposable == DisposableHelper.DISPOSED) {
                return false;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, disposable, DisposableHelper.DISPOSED));
        if (disposable != null) {
            disposable.dispose();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return DisposableHelper.FlutterError(this.ColorUtils.get());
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
        Throwable th = this.ColorUtilsCompanion;
        if (th == null) {
            return this.FlutterError;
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
        Throwable th = this.ColorUtilsCompanion;
        if (th == null) {
            return this.FlutterError;
        }
        throw new ExecutionException(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.IsEnabledMessage(this.ColorUtils, disposable);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        if (this.FlutterError == null) {
            this.FlutterError = t;
        } else {
            this.ColorUtils.get().dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        Disposable disposable;
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = th;
            do {
                disposable = this.ColorUtils.get();
                if (disposable == this || disposable == DisposableHelper.DISPOSED) {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                    return;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, disposable, this));
            countDown();
            return;
        }
        RxJavaPlugins.IsEnabledMessageCompanion(th);
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        Disposable disposable;
        if (this.FlutterError == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            disposable = this.ColorUtils.get();
            if (disposable == this || disposable == DisposableHelper.DISPOSED) {
                return;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, disposable, this));
        countDown();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return isDone();
    }
}
