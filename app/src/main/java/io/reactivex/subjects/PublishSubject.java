package io.reactivex.subjects;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class PublishSubject<T> extends Subject<T> {
    static final PublishDisposable[] ColorUtils = new PublishDisposable[0];
    static final PublishDisposable[] FlutterError = new PublishDisposable[0];
    Throwable IsEnabledMessage;
    final AtomicReference<PublishDisposable<T>[]> IsEnabledMessageCompanion = new AtomicReference<>(FlutterError);

    @CheckReturnValue
    public static <T> PublishSubject<T> IsEnabledMessage() {
        return new PublishSubject<>();
    }

    PublishSubject() {
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        PublishDisposable<T> publishDisposable = new PublishDisposable<>(observer, this);
        observer.onSubscribe(publishDisposable);
        do {
            publishDisposableArr = this.IsEnabledMessageCompanion.get();
            if (publishDisposableArr == ColorUtils) {
                Throwable th = this.IsEnabledMessage;
                if (th != null) {
                    observer.onError(th);
                    return;
                } else {
                    observer.onComplete();
                    return;
                }
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, publishDisposableArr, publishDisposableArr2));
        if (publishDisposable.isDisposed()) {
            IsEnabledMessageCompanion(publishDisposable);
        }
    }

    final void IsEnabledMessageCompanion(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = this.IsEnabledMessageCompanion.get();
            if (publishDisposableArr == ColorUtils || publishDisposableArr == FlutterError) {
                return;
            }
            int length = publishDisposableArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (publishDisposableArr[i] == publishDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                publishDisposableArr2 = FlutterError;
            } else {
                PublishDisposable[] publishDisposableArr3 = new PublishDisposable[length - 1];
                System.arraycopy(publishDisposableArr, 0, publishDisposableArr3, 0, i);
                System.arraycopy(publishDisposableArr, i + 1, publishDisposableArr3, i, (length - i) - 1);
                publishDisposableArr2 = publishDisposableArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, publishDisposableArr, publishDisposableArr2));
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (this.IsEnabledMessageCompanion.get() == ColorUtils) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishDisposable<T> publishDisposable : this.IsEnabledMessageCompanion.get()) {
            if (!publishDisposable.get()) {
                publishDisposable.IsEnabledMessage.onNext(t);
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishDisposable<T>[] publishDisposableArr = this.IsEnabledMessageCompanion.get();
        PublishDisposable<T>[] publishDisposableArr2 = ColorUtils;
        if (publishDisposableArr == publishDisposableArr2) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.IsEnabledMessage = th;
        for (PublishDisposable<T> publishDisposable : this.IsEnabledMessageCompanion.getAndSet(publishDisposableArr2)) {
            if (publishDisposable.get()) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                publishDisposable.IsEnabledMessage.onError(th);
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        PublishDisposable<T>[] publishDisposableArr = this.IsEnabledMessageCompanion.get();
        PublishDisposable<T>[] publishDisposableArr2 = ColorUtils;
        if (publishDisposableArr == publishDisposableArr2) {
            return;
        }
        for (PublishDisposable<T> publishDisposable : this.IsEnabledMessageCompanion.getAndSet(publishDisposableArr2)) {
            if (!publishDisposable.get()) {
                publishDisposable.IsEnabledMessage.onComplete();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class PublishDisposable<T> extends AtomicBoolean implements Disposable {
        final PublishSubject<T> ColorUtils;
        final Observer<? super T> IsEnabledMessage;

        PublishDisposable(Observer<? super T> observer, PublishSubject<T> publishSubject) {
            this.IsEnabledMessage = observer;
            this.ColorUtils = publishSubject;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (compareAndSet(false, true)) {
                this.ColorUtils.IsEnabledMessageCompanion(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get();
        }
    }
}
