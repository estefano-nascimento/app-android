package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableAmb extends Completable {
    private final Iterable<? extends CompletableSource> ColorUtilsCompanion;
    private final CompletableSource[] IsEnabledMessageCompanion;

    public CompletableAmb(CompletableSource[] completableSourceArr, Iterable<? extends CompletableSource> iterable) {
        this.IsEnabledMessageCompanion = completableSourceArr;
        this.ColorUtilsCompanion = iterable;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        int length;
        CompletableSource[] completableSourceArr = this.IsEnabledMessageCompanion;
        if (completableSourceArr == null) {
            completableSourceArr = new CompletableSource[8];
            try {
                length = 0;
                for (CompletableSource completableSource : this.ColorUtilsCompanion) {
                    if (completableSource == null) {
                        EmptyDisposable.IsEnabledMessageCompanion(new NullPointerException("One of the sources is null"), completableObserver);
                        return;
                    }
                    if (length == completableSourceArr.length) {
                        CompletableSource[] completableSourceArr2 = new CompletableSource[(length >> 2) + length];
                        System.arraycopy(completableSourceArr, 0, completableSourceArr2, 0, length);
                        completableSourceArr = completableSourceArr2;
                    }
                    completableSourceArr[length] = completableSource;
                    length++;
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                EmptyDisposable.IsEnabledMessageCompanion(th, completableObserver);
                return;
            }
        } else {
            length = completableSourceArr.length;
        }
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.onSubscribe(compositeDisposable);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i = 0; i < length; i++) {
            CompletableSource completableSource2 = completableSourceArr[i];
            if (compositeDisposable.isDisposed()) {
                return;
            }
            if (completableSource2 == null) {
                Throwable nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    compositeDisposable.dispose();
                    completableObserver.onError(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.IsEnabledMessageCompanion(nullPointerException);
                    return;
                }
            }
            completableSource2.subscribe(new Amb(atomicBoolean, compositeDisposable, completableObserver));
        }
        if (length == 0) {
            completableObserver.onComplete();
        }
    }

    static final class Amb implements CompletableObserver {
        Disposable ColorUtilsCompanion;
        final CompletableObserver FlutterError;
        final CompositeDisposable IsEnabledMessage;
        final AtomicBoolean IsEnabledMessageCompanion;

        Amb(AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, CompletableObserver completableObserver) {
            this.IsEnabledMessageCompanion = atomicBoolean;
            this.IsEnabledMessage = compositeDisposable;
            this.FlutterError = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                this.IsEnabledMessage.dispose();
                this.FlutterError.onComplete();
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                this.IsEnabledMessage.dispose();
                this.FlutterError.onError(th);
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            this.ColorUtilsCompanion = disposable;
            this.IsEnabledMessage.ColorUtilsCompanion(disposable);
        }
    }
}
