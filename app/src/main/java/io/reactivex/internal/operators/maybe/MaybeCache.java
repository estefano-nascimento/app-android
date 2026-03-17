package io.reactivex.internal.operators.maybe;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeCache<T> extends Maybe<T> implements MaybeObserver<T> {
    static final CacheDisposable[] ColorUtilsCompanion = new CacheDisposable[0];
    static final CacheDisposable[] IsEnabledMessageCompanion = new CacheDisposable[0];
    Throwable ColorUtils;
    final AtomicReference<MaybeSource<T>> FlutterError;
    final AtomicReference<CacheDisposable<T>[]> IsEnabledMessage = new AtomicReference<>(ColorUtilsCompanion);
    T ToggleMessageCompanion;

    @Override // io.reactivex.MaybeObserver
    public final void onSubscribe(Disposable disposable) {
    }

    public MaybeCache(MaybeSource<T> maybeSource) {
        this.FlutterError = new AtomicReference<>(maybeSource);
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(maybeObserver, this);
        maybeObserver.onSubscribe(cacheDisposable);
        do {
            cacheDisposableArr = this.IsEnabledMessage.get();
            if (cacheDisposableArr == IsEnabledMessageCompanion) {
                if (cacheDisposable.isDisposed()) {
                    return;
                }
                Throwable th = this.ColorUtils;
                if (th != null) {
                    maybeObserver.onError(th);
                    return;
                }
                T t = this.ToggleMessageCompanion;
                if (t != null) {
                    maybeObserver.onSuccess(t);
                    return;
                } else {
                    maybeObserver.onComplete();
                    return;
                }
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, cacheDisposableArr, cacheDisposableArr2));
        if (cacheDisposable.isDisposed()) {
            ColorUtilsCompanion(cacheDisposable);
            return;
        }
        MaybeSource<T> andSet = this.FlutterError.getAndSet(null);
        if (andSet != null) {
            andSet.subscribe(this);
        }
    }

    @Override // io.reactivex.MaybeObserver
    public final void onSuccess(T t) {
        this.ToggleMessageCompanion = t;
        for (CacheDisposable<T> cacheDisposable : this.IsEnabledMessage.getAndSet(IsEnabledMessageCompanion)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.ColorUtils.onSuccess(t);
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    public final void onError(Throwable th) {
        this.ColorUtils = th;
        for (CacheDisposable<T> cacheDisposable : this.IsEnabledMessage.getAndSet(IsEnabledMessageCompanion)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.ColorUtils.onError(th);
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    public final void onComplete() {
        for (CacheDisposable<T> cacheDisposable : this.IsEnabledMessage.getAndSet(IsEnabledMessageCompanion)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.ColorUtils.onComplete();
            }
        }
    }

    final void ColorUtilsCompanion(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.IsEnabledMessage.get();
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
                cacheDisposableArr2 = ColorUtilsCompanion;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i);
                System.arraycopy(cacheDisposableArr, i + 1, cacheDisposableArr3, i, (length - i) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, cacheDisposableArr, cacheDisposableArr2));
    }

    static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements Disposable {
        final MaybeObserver<? super T> ColorUtils;

        CacheDisposable(MaybeObserver<? super T> maybeObserver, MaybeCache<T> maybeCache) {
            super(maybeCache);
            this.ColorUtils = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            MaybeCache<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.ColorUtilsCompanion(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == null;
        }
    }
}
