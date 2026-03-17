package io.reactivex.subjects;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class AsyncSubject<T> extends Subject<T> {
    static final AsyncDisposable[] ColorUtils = new AsyncDisposable[0];
    static final AsyncDisposable[] IsEnabledMessage = new AsyncDisposable[0];
    T ColorUtilsCompanion;
    final AtomicReference<AsyncDisposable<T>[]> FlutterError = new AtomicReference<>(ColorUtils);
    Throwable IsEnabledMessageCompanion;

    AsyncSubject() {
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (this.FlutterError.get() == IsEnabledMessage) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.FlutterError.get() == IsEnabledMessage) {
            return;
        }
        this.ColorUtilsCompanion = t;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncDisposable<T>[] asyncDisposableArr = this.FlutterError.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = IsEnabledMessage;
        if (asyncDisposableArr == asyncDisposableArr2) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.ColorUtilsCompanion = null;
        this.IsEnabledMessageCompanion = th;
        for (AsyncDisposable<T> asyncDisposable : this.FlutterError.getAndSet(asyncDisposableArr2)) {
            asyncDisposable.FlutterError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        AsyncDisposable<T>[] asyncDisposableArr = this.FlutterError.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = IsEnabledMessage;
        if (asyncDisposableArr == asyncDisposableArr2) {
            return;
        }
        T t = this.ColorUtilsCompanion;
        AsyncDisposable<T>[] andSet = this.FlutterError.getAndSet(asyncDisposableArr2);
        int i = 0;
        if (t == null) {
            int length = andSet.length;
            while (i < length) {
                andSet[i].ColorUtils();
                i++;
            }
            return;
        }
        int length2 = andSet.length;
        while (i < length2) {
            andSet[i].IsEnabledMessageCompanion(t);
            i++;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        AsyncDisposable<T> asyncDisposable = new AsyncDisposable<>(observer, this);
        observer.onSubscribe(asyncDisposable);
        do {
            asyncDisposableArr = this.FlutterError.get();
            if (asyncDisposableArr == IsEnabledMessage) {
                Throwable th = this.IsEnabledMessageCompanion;
                if (th != null) {
                    observer.onError(th);
                    return;
                }
                T t = this.ColorUtilsCompanion;
                if (t != null) {
                    asyncDisposable.IsEnabledMessageCompanion(t);
                    return;
                } else {
                    asyncDisposable.ColorUtils();
                    return;
                }
            }
            int length = asyncDisposableArr.length;
            asyncDisposableArr2 = new AsyncDisposable[length + 1];
            System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, length);
            asyncDisposableArr2[length] = asyncDisposable;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, asyncDisposableArr, asyncDisposableArr2));
        if (asyncDisposable.isDisposed()) {
            IsEnabledMessageCompanion(asyncDisposable);
        }
    }

    final void IsEnabledMessageCompanion(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.FlutterError.get();
            int length = asyncDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (asyncDisposableArr[i] == asyncDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                asyncDisposableArr2 = ColorUtils;
            } else {
                AsyncDisposable[] asyncDisposableArr3 = new AsyncDisposable[length - 1];
                System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr3, 0, i);
                System.arraycopy(asyncDisposableArr, i + 1, asyncDisposableArr3, i, (length - i) - 1);
                asyncDisposableArr2 = asyncDisposableArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, asyncDisposableArr, asyncDisposableArr2));
    }

    static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {
        final AsyncSubject<T> IsEnabledMessage;

        AsyncDisposable(Observer<? super T> observer, AsyncSubject<T> asyncSubject) {
            super(observer);
            this.IsEnabledMessage = asyncSubject;
        }

        final void ColorUtils() {
            if (isDisposed()) {
                return;
            }
            this.ColorUtilsCompanion.onComplete();
        }

        final void FlutterError(Throwable th) {
            if (isDisposed()) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        public final void dispose() {
            if (getAndSet(4) != 4) {
                this.IsEnabledMessage.IsEnabledMessageCompanion(this);
            }
        }
    }
}
