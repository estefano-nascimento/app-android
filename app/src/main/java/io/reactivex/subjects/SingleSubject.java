package io.reactivex.subjects;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleSubject<T> extends Single<T> implements SingleObserver<T> {
    Throwable ColorUtilsCompanion;
    final AtomicBoolean FlutterError = new AtomicBoolean();
    final AtomicReference<SingleDisposable<T>[]> IsEnabledMessageCompanion = new AtomicReference<>(IsEnabledMessage);
    T WakelockPlusApi;
    static final SingleDisposable[] IsEnabledMessage = new SingleDisposable[0];
    static final SingleDisposable[] ColorUtils = new SingleDisposable[0];

    @CheckReturnValue
    public static <T> SingleSubject<T> IsEnabledMessageCompanion() {
        return new SingleSubject<>();
    }

    SingleSubject() {
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        if (this.IsEnabledMessageCompanion.get() == ColorUtils) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t) {
        ObjectHelper.ColorUtils((Object) t, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.FlutterError.compareAndSet(false, true)) {
            this.WakelockPlusApi = t;
            for (SingleDisposable<T> singleDisposable : this.IsEnabledMessageCompanion.getAndSet(ColorUtils)) {
                singleDisposable.IsEnabledMessage.onSuccess(t);
            }
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.FlutterError.compareAndSet(false, true)) {
            this.ColorUtilsCompanion = th;
            for (SingleDisposable<T> singleDisposable : this.IsEnabledMessageCompanion.getAndSet(ColorUtils)) {
                singleDisposable.IsEnabledMessage.onError(th);
            }
            return;
        }
        RxJavaPlugins.IsEnabledMessageCompanion(th);
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        SingleDisposable<T> singleDisposable = new SingleDisposable<>(singleObserver, this);
        singleObserver.onSubscribe(singleDisposable);
        do {
            singleDisposableArr = this.IsEnabledMessageCompanion.get();
            if (singleDisposableArr == ColorUtils) {
                Throwable th = this.ColorUtilsCompanion;
                if (th != null) {
                    singleObserver.onError(th);
                    return;
                } else {
                    singleObserver.onSuccess(this.WakelockPlusApi);
                    return;
                }
            }
            int length = singleDisposableArr.length;
            singleDisposableArr2 = new SingleDisposable[length + 1];
            System.arraycopy(singleDisposableArr, 0, singleDisposableArr2, 0, length);
            singleDisposableArr2[length] = singleDisposable;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, singleDisposableArr, singleDisposableArr2));
        if (singleDisposable.isDisposed()) {
            IsEnabledMessage(singleDisposable);
        }
    }

    final void IsEnabledMessage(SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        do {
            singleDisposableArr = this.IsEnabledMessageCompanion.get();
            int length = singleDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (singleDisposableArr[i] == singleDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                singleDisposableArr2 = IsEnabledMessage;
            } else {
                SingleDisposable[] singleDisposableArr3 = new SingleDisposable[length - 1];
                System.arraycopy(singleDisposableArr, 0, singleDisposableArr3, 0, i);
                System.arraycopy(singleDisposableArr, i + 1, singleDisposableArr3, i, (length - i) - 1);
                singleDisposableArr2 = singleDisposableArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, singleDisposableArr, singleDisposableArr2));
    }

    static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements Disposable {
        final SingleObserver<? super T> IsEnabledMessage;

        SingleDisposable(SingleObserver<? super T> singleObserver, SingleSubject<T> singleSubject) {
            this.IsEnabledMessage = singleObserver;
            lazySet(singleSubject);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            SingleSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.IsEnabledMessage(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == null;
        }
    }
}
