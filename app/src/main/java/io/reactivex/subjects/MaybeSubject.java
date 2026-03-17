package io.reactivex.subjects;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeSubject<T> extends Maybe<T> implements MaybeObserver<T> {
    static final MaybeDisposable[] ColorUtils = new MaybeDisposable[0];
    static final MaybeDisposable[] IsEnabledMessage = new MaybeDisposable[0];
    Throwable ColorUtilsCompanion;
    final AtomicBoolean FlutterError = new AtomicBoolean();
    final AtomicReference<MaybeDisposable<T>[]> IsEnabledMessageCompanion = new AtomicReference<>(ColorUtils);
    T WakelockPlusApiCompanion;

    MaybeSubject() {
    }

    @Override // io.reactivex.MaybeObserver
    public final void onSubscribe(Disposable disposable) {
        if (this.IsEnabledMessageCompanion.get() == IsEnabledMessage) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.MaybeObserver
    public final void onSuccess(T t) {
        ObjectHelper.ColorUtils((Object) t, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.FlutterError.compareAndSet(false, true)) {
            this.WakelockPlusApiCompanion = t;
            for (MaybeDisposable<T> maybeDisposable : this.IsEnabledMessageCompanion.getAndSet(IsEnabledMessage)) {
                maybeDisposable.IsEnabledMessageCompanion.onSuccess(t);
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.FlutterError.compareAndSet(false, true)) {
            this.ColorUtilsCompanion = th;
            for (MaybeDisposable<T> maybeDisposable : this.IsEnabledMessageCompanion.getAndSet(IsEnabledMessage)) {
                maybeDisposable.IsEnabledMessageCompanion.onError(th);
            }
            return;
        }
        RxJavaPlugins.IsEnabledMessageCompanion(th);
    }

    @Override // io.reactivex.MaybeObserver
    public final void onComplete() {
        if (this.FlutterError.compareAndSet(false, true)) {
            for (MaybeDisposable<T> maybeDisposable : this.IsEnabledMessageCompanion.getAndSet(IsEnabledMessage)) {
                maybeDisposable.IsEnabledMessageCompanion.onComplete();
            }
        }
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        MaybeDisposable<T> maybeDisposable = new MaybeDisposable<>(maybeObserver, this);
        maybeObserver.onSubscribe(maybeDisposable);
        do {
            maybeDisposableArr = this.IsEnabledMessageCompanion.get();
            if (maybeDisposableArr == IsEnabledMessage) {
                Throwable th = this.ColorUtilsCompanion;
                if (th != null) {
                    maybeObserver.onError(th);
                    return;
                }
                T t = this.WakelockPlusApiCompanion;
                if (t == null) {
                    maybeObserver.onComplete();
                    return;
                } else {
                    maybeObserver.onSuccess(t);
                    return;
                }
            }
            int length = maybeDisposableArr.length;
            maybeDisposableArr2 = new MaybeDisposable[length + 1];
            System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr2, 0, length);
            maybeDisposableArr2[length] = maybeDisposable;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, maybeDisposableArr, maybeDisposableArr2));
        if (maybeDisposable.isDisposed()) {
            IsEnabledMessageCompanion(maybeDisposable);
        }
    }

    final void IsEnabledMessageCompanion(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        do {
            maybeDisposableArr = this.IsEnabledMessageCompanion.get();
            int length = maybeDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (maybeDisposableArr[i] == maybeDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                maybeDisposableArr2 = ColorUtils;
            } else {
                MaybeDisposable[] maybeDisposableArr3 = new MaybeDisposable[length - 1];
                System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr3, 0, i);
                System.arraycopy(maybeDisposableArr, i + 1, maybeDisposableArr3, i, (length - i) - 1);
                maybeDisposableArr2 = maybeDisposableArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, maybeDisposableArr, maybeDisposableArr2));
    }

    static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements Disposable {
        final MaybeObserver<? super T> IsEnabledMessageCompanion;

        MaybeDisposable(MaybeObserver<? super T> maybeObserver, MaybeSubject<T> maybeSubject) {
            this.IsEnabledMessageCompanion = maybeObserver;
            lazySet(maybeSubject);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            MaybeSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.IsEnabledMessageCompanion(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == null;
        }
    }
}
