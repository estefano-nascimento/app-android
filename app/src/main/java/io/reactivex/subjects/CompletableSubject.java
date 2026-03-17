package io.reactivex.subjects;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableSubject extends Completable implements CompletableObserver {
    public Throwable IsEnabledMessageCompanion;
    static final CompletableDisposable[] FlutterError = new CompletableDisposable[0];
    public static final CompletableDisposable[] ColorUtilsCompanion = new CompletableDisposable[0];
    final AtomicBoolean IsEnabledMessage = new AtomicBoolean();
    public final AtomicReference<CompletableDisposable[]> ColorUtils = new AtomicReference<>(FlutterError);

    @CheckReturnValue
    public static CompletableSubject ColorUtils() {
        return new CompletableSubject();
    }

    CompletableSubject() {
    }

    @Override // io.reactivex.CompletableObserver
    public final void onSubscribe(Disposable disposable) {
        if (this.ColorUtils.get() == ColorUtilsCompanion) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.CompletableObserver
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.IsEnabledMessage.compareAndSet(false, true)) {
            this.IsEnabledMessageCompanion = th;
            for (CompletableDisposable completableDisposable : this.ColorUtils.getAndSet(ColorUtilsCompanion)) {
                completableDisposable.IsEnabledMessage.onError(th);
            }
            return;
        }
        RxJavaPlugins.IsEnabledMessageCompanion(th);
    }

    @Override // io.reactivex.CompletableObserver
    public final void onComplete() {
        if (this.IsEnabledMessage.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : this.ColorUtils.getAndSet(ColorUtilsCompanion)) {
                completableDisposable.IsEnabledMessage.onComplete();
            }
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        CompletableDisposable completableDisposable = new CompletableDisposable(completableObserver, this);
        completableObserver.onSubscribe(completableDisposable);
        do {
            completableDisposableArr = this.ColorUtils.get();
            if (completableDisposableArr == ColorUtilsCompanion) {
                Throwable th = this.IsEnabledMessageCompanion;
                if (th != null) {
                    completableObserver.onError(th);
                    return;
                } else {
                    completableObserver.onComplete();
                    return;
                }
            }
            int length = completableDisposableArr.length;
            completableDisposableArr2 = new CompletableDisposable[length + 1];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, completableDisposableArr, completableDisposableArr2));
        if (completableDisposable.isDisposed()) {
            FlutterError(completableDisposable);
        }
    }

    final void FlutterError(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.ColorUtils.get();
            int length = completableDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (completableDisposableArr[i] == completableDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                completableDisposableArr2 = FlutterError;
            } else {
                CompletableDisposable[] completableDisposableArr3 = new CompletableDisposable[length - 1];
                System.arraycopy(completableDisposableArr, 0, completableDisposableArr3, 0, i);
                System.arraycopy(completableDisposableArr, i + 1, completableDisposableArr3, i, (length - i) - 1);
                completableDisposableArr2 = completableDisposableArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, completableDisposableArr, completableDisposableArr2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements Disposable {
        final CompletableObserver IsEnabledMessage;

        CompletableDisposable(CompletableObserver completableObserver, CompletableSubject completableSubject) {
            this.IsEnabledMessage = completableObserver;
            lazySet(completableSubject);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            CompletableSubject andSet = getAndSet(null);
            if (andSet != null) {
                andSet.FlutterError(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == null;
        }
    }
}
