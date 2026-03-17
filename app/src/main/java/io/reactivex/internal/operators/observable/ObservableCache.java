package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableCache<T> extends AbstractObservableWithUpstream<T, T> implements Observer<T> {
    Node<T> ArtificialStackFrames;
    final int ColorUtilsCompanion;
    volatile boolean IsEnabledMessageCompanion;
    final Node<T> Messages_gKt;
    final AtomicBoolean ToggleMessage;
    volatile long ToggleMessageCompanion;
    final AtomicReference<CacheDisposable<T>[]> WakelockPlusApi;
    int WakelockPlusApiCodec;
    Throwable WakelockPlusApiCompanion;
    static final CacheDisposable[] IsEnabledMessage = new CacheDisposable[0];
    static final CacheDisposable[] ColorUtils = new CacheDisposable[0];

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
    }

    public ObservableCache(Observable<T> observable, int i) {
        super(observable);
        this.ColorUtilsCompanion = i;
        this.ToggleMessage = new AtomicBoolean();
        Node<T> node = new Node<>(i);
        this.Messages_gKt = node;
        this.ArtificialStackFrames = node;
        this.WakelockPlusApi = new AtomicReference<>(IsEnabledMessage);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(observer, this);
        observer.onSubscribe(cacheDisposable);
        do {
            cacheDisposableArr = this.WakelockPlusApi.get();
            if (cacheDisposableArr == ColorUtils) {
                break;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApi, cacheDisposableArr, cacheDisposableArr2));
        if (!this.ToggleMessage.get() && this.ToggleMessage.compareAndSet(false, true)) {
            this.FlutterError.subscribe(this);
        } else {
            IsEnabledMessage(cacheDisposable);
        }
    }

    private void IsEnabledMessage(CacheDisposable<T> cacheDisposable) {
        if (cacheDisposable.getAndIncrement() != 0) {
            return;
        }
        long j = cacheDisposable.ColorUtils;
        int i = cacheDisposable.IsEnabledMessageCompanion;
        Node<T> node = cacheDisposable.ColorUtilsCompanion;
        Observer<? super T> observer = cacheDisposable.FlutterError;
        int i2 = this.ColorUtilsCompanion;
        int iAddAndGet = 1;
        while (!cacheDisposable.IsEnabledMessage) {
            boolean z = this.IsEnabledMessageCompanion;
            boolean z2 = this.ToggleMessageCompanion == j;
            if (z && z2) {
                cacheDisposable.ColorUtilsCompanion = null;
                Throwable th = this.WakelockPlusApiCompanion;
                if (th != null) {
                    observer.onError(th);
                    return;
                } else {
                    observer.onComplete();
                    return;
                }
            }
            if (!z2) {
                if (i == i2) {
                    node = node.ColorUtils;
                    i = 0;
                }
                observer.onNext(node.FlutterError[i]);
                i++;
                j++;
            } else {
                cacheDisposable.ColorUtils = j;
                cacheDisposable.IsEnabledMessageCompanion = i;
                cacheDisposable.ColorUtilsCompanion = node;
                iAddAndGet = cacheDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        cacheDisposable.ColorUtilsCompanion = null;
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        int i = this.WakelockPlusApiCodec;
        if (i == this.ColorUtilsCompanion) {
            Node<T> node = new Node<>(i);
            node.FlutterError[0] = t;
            this.WakelockPlusApiCodec = 1;
            this.ArtificialStackFrames.ColorUtils = node;
            this.ArtificialStackFrames = node;
        } else {
            this.ArtificialStackFrames.FlutterError[i] = t;
            this.WakelockPlusApiCodec = i + 1;
        }
        this.ToggleMessageCompanion++;
        for (CacheDisposable<T> cacheDisposable : this.WakelockPlusApi.get()) {
            IsEnabledMessage(cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.WakelockPlusApiCompanion = th;
        this.IsEnabledMessageCompanion = true;
        for (CacheDisposable<T> cacheDisposable : this.WakelockPlusApi.getAndSet(ColorUtils)) {
            IsEnabledMessage(cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.IsEnabledMessageCompanion = true;
        for (CacheDisposable<T> cacheDisposable : this.WakelockPlusApi.getAndSet(ColorUtils)) {
            IsEnabledMessage(cacheDisposable);
        }
    }

    static final class CacheDisposable<T> extends AtomicInteger implements Disposable {
        long ColorUtils;
        Node<T> ColorUtilsCompanion;
        final Observer<? super T> FlutterError;
        volatile boolean IsEnabledMessage;
        int IsEnabledMessageCompanion;
        final ObservableCache<T> ToggleMessageCompanion;

        CacheDisposable(Observer<? super T> observer, ObservableCache<T> observableCache) {
            this.FlutterError = observer;
            this.ToggleMessageCompanion = observableCache;
            this.ColorUtilsCompanion = observableCache.Messages_gKt;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            CacheDisposable<T>[] cacheDisposableArr;
            CacheDisposable[] cacheDisposableArr2;
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            ObservableCache<T> observableCache = this.ToggleMessageCompanion;
            do {
                cacheDisposableArr = observableCache.WakelockPlusApi.get();
                int length = cacheDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (cacheDisposableArr[i] == this) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    cacheDisposableArr2 = ObservableCache.IsEnabledMessage;
                } else {
                    CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                    System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i);
                    System.arraycopy(cacheDisposableArr, i + 1, cacheDisposableArr3, i, (length - i) - 1);
                    cacheDisposableArr2 = cacheDisposableArr3;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(observableCache.WakelockPlusApi, cacheDisposableArr, cacheDisposableArr2));
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }
    }

    static final class Node<T> {
        volatile Node<T> ColorUtils;
        final T[] FlutterError;

        Node(int i) {
            this.FlutterError = (T[]) new Object[i];
        }
    }
}
