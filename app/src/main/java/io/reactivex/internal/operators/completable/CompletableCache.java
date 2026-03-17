package io.reactivex.internal.operators.completable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableCache extends Completable implements CompletableObserver {
    static final InnerCompletableCache[] FlutterError = new InnerCompletableCache[0];
    static final InnerCompletableCache[] IsEnabledMessageCompanion = new InnerCompletableCache[0];
    final AtomicReference<InnerCompletableCache[]> ColorUtils = new AtomicReference<>(FlutterError);
    final AtomicBoolean ColorUtilsCompanion = new AtomicBoolean();
    Throwable IsEnabledMessage;
    final CompletableSource ToggleMessageCompanion;

    @Override // io.reactivex.CompletableObserver
    public final void onSubscribe(Disposable disposable) {
    }

    public CompletableCache(CompletableSource completableSource) {
        this.ToggleMessageCompanion = completableSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        InnerCompletableCache innerCompletableCache = new InnerCompletableCache(completableObserver);
        completableObserver.onSubscribe(innerCompletableCache);
        do {
            innerCompletableCacheArr = this.ColorUtils.get();
            if (innerCompletableCacheArr == IsEnabledMessageCompanion) {
                Throwable th = this.IsEnabledMessage;
                if (th != null) {
                    completableObserver.onError(th);
                    return;
                } else {
                    completableObserver.onComplete();
                    return;
                }
            }
            int length = innerCompletableCacheArr.length;
            innerCompletableCacheArr2 = new InnerCompletableCache[length + 1];
            System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr2, 0, length);
            innerCompletableCacheArr2[length] = innerCompletableCache;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, innerCompletableCacheArr, innerCompletableCacheArr2));
        if (innerCompletableCache.isDisposed()) {
            ColorUtils(innerCompletableCache);
        }
        if (this.ColorUtilsCompanion.compareAndSet(false, true)) {
            this.ToggleMessageCompanion.subscribe(this);
        }
    }

    @Override // io.reactivex.CompletableObserver
    public final void onError(Throwable th) {
        this.IsEnabledMessage = th;
        for (InnerCompletableCache innerCompletableCache : this.ColorUtils.getAndSet(IsEnabledMessageCompanion)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.IsEnabledMessage.onError(th);
            }
        }
    }

    @Override // io.reactivex.CompletableObserver
    public final void onComplete() {
        for (InnerCompletableCache innerCompletableCache : this.ColorUtils.getAndSet(IsEnabledMessageCompanion)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.IsEnabledMessage.onComplete();
            }
        }
    }

    final void ColorUtils(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = this.ColorUtils.get();
            int length = innerCompletableCacheArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (innerCompletableCacheArr[i] == innerCompletableCache) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                innerCompletableCacheArr2 = FlutterError;
            } else {
                InnerCompletableCache[] innerCompletableCacheArr3 = new InnerCompletableCache[length - 1];
                System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr3, 0, i);
                System.arraycopy(innerCompletableCacheArr, i + 1, innerCompletableCacheArr3, i, (length - i) - 1);
                innerCompletableCacheArr2 = innerCompletableCacheArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, innerCompletableCacheArr, innerCompletableCacheArr2));
    }

    final class InnerCompletableCache extends AtomicBoolean implements Disposable {
        final CompletableObserver IsEnabledMessage;

        InnerCompletableCache(CompletableObserver completableObserver) {
            this.IsEnabledMessage = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (compareAndSet(false, true)) {
                CompletableCache.this.ColorUtils(this);
            }
        }
    }
}
