package io.reactivex.internal.operators.single;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleCache<T> extends Single<T> implements SingleObserver<T> {
    final SingleSource<? extends T> ColorUtilsCompanion;
    Throwable IsEnabledMessage;
    T WakelockPlusApiCompanion;
    static final CacheDisposable[] IsEnabledMessageCompanion = new CacheDisposable[0];
    static final CacheDisposable[] ColorUtils = new CacheDisposable[0];
    final AtomicInteger ToggleMessageCompanion = new AtomicInteger();
    final AtomicReference<CacheDisposable<T>[]> FlutterError = new AtomicReference<>(IsEnabledMessageCompanion);

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
    }

    public SingleCache(SingleSource<? extends T> singleSource) {
        this.ColorUtilsCompanion = singleSource;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(singleObserver, this);
        singleObserver.onSubscribe(cacheDisposable);
        do {
            cacheDisposableArr = this.FlutterError.get();
            if (cacheDisposableArr == ColorUtils) {
                Throwable th = this.IsEnabledMessage;
                if (th != null) {
                    singleObserver.onError(th);
                    return;
                } else {
                    singleObserver.onSuccess(this.WakelockPlusApiCompanion);
                    return;
                }
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, cacheDisposableArr, cacheDisposableArr2));
        if (cacheDisposable.isDisposed()) {
            IsEnabledMessage(cacheDisposable);
        }
        if (this.ToggleMessageCompanion.getAndIncrement() == 0) {
            this.ColorUtilsCompanion.subscribe(this);
        }
    }

    final void IsEnabledMessage(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.FlutterError.get();
            int length = cacheDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (cacheDisposableArr[i] == cacheDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                cacheDisposableArr2 = IsEnabledMessageCompanion;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i);
                System.arraycopy(cacheDisposableArr, i + 1, cacheDisposableArr3, i, (length - i) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t) {
        this.WakelockPlusApiCompanion = t;
        for (CacheDisposable<T> cacheDisposable : this.FlutterError.getAndSet(ColorUtils)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.ColorUtilsCompanion.onSuccess(t);
            }
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.IsEnabledMessage = th;
        for (CacheDisposable<T> cacheDisposable : this.FlutterError.getAndSet(ColorUtils)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.ColorUtilsCompanion.onError(th);
            }
        }
    }

    static final class CacheDisposable<T> extends AtomicBoolean implements Disposable {
        final SingleObserver<? super T> ColorUtilsCompanion;
        final SingleCache<T> IsEnabledMessage;

        CacheDisposable(SingleObserver<? super T> singleObserver, SingleCache<T> singleCache) {
            this.ColorUtilsCompanion = singleObserver;
            this.IsEnabledMessage = singleCache;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (compareAndSet(false, true)) {
                this.IsEnabledMessage.IsEnabledMessage(this);
            }
        }
    }
}
