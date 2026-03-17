package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeAmb<T> extends Maybe<T> {
    private final MaybeSource<? extends T>[] ColorUtils;
    private final Iterable<? extends MaybeSource<? extends T>> ColorUtilsCompanion;

    public MaybeAmb(MaybeSource<? extends T>[] maybeSourceArr, Iterable<? extends MaybeSource<? extends T>> iterable) {
        this.ColorUtils = maybeSourceArr;
        this.ColorUtilsCompanion = iterable;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        int length;
        MaybeSource<? extends T>[] maybeSourceArr = this.ColorUtils;
        if (maybeSourceArr == null) {
            maybeSourceArr = new MaybeSource[8];
            try {
                length = 0;
                for (MaybeSource<? extends T> maybeSource : this.ColorUtilsCompanion) {
                    if (maybeSource == null) {
                        EmptyDisposable.IsEnabledMessageCompanion(new NullPointerException("One of the sources is null"), maybeObserver);
                        return;
                    }
                    if (length == maybeSourceArr.length) {
                        MaybeSource<? extends T>[] maybeSourceArr2 = new MaybeSource[(length >> 2) + length];
                        System.arraycopy(maybeSourceArr, 0, maybeSourceArr2, 0, length);
                        maybeSourceArr = maybeSourceArr2;
                    }
                    maybeSourceArr[length] = maybeSource;
                    length++;
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                EmptyDisposable.IsEnabledMessageCompanion(th, maybeObserver);
                return;
            }
        } else {
            length = maybeSourceArr.length;
        }
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        maybeObserver.onSubscribe(compositeDisposable);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i = 0; i < length; i++) {
            MaybeSource<? extends T> maybeSource2 = maybeSourceArr[i];
            if (compositeDisposable.isDisposed()) {
                return;
            }
            if (maybeSource2 == null) {
                compositeDisposable.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the MaybeSources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    maybeObserver.onError(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.IsEnabledMessageCompanion(nullPointerException);
                    return;
                }
            }
            maybeSource2.subscribe(new AmbMaybeObserver(maybeObserver, compositeDisposable, atomicBoolean));
        }
        if (length == 0) {
            maybeObserver.onComplete();
        }
    }

    static final class AmbMaybeObserver<T> implements MaybeObserver<T> {
        final AtomicBoolean ColorUtilsCompanion;
        Disposable FlutterError;
        final CompositeDisposable IsEnabledMessage;
        final MaybeObserver<? super T> IsEnabledMessageCompanion;

        AmbMaybeObserver(MaybeObserver<? super T> maybeObserver, CompositeDisposable compositeDisposable, AtomicBoolean atomicBoolean) {
            this.IsEnabledMessageCompanion = maybeObserver;
            this.IsEnabledMessage = compositeDisposable;
            this.ColorUtilsCompanion = atomicBoolean;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            this.FlutterError = disposable;
            this.IsEnabledMessage.ColorUtilsCompanion(disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            if (this.ColorUtilsCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessage.IsEnabledMessageCompanion(this.FlutterError);
                this.IsEnabledMessage.dispose();
                this.IsEnabledMessageCompanion.onSuccess(t);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessage.IsEnabledMessageCompanion(this.FlutterError);
                this.IsEnabledMessage.dispose();
                this.IsEnabledMessageCompanion.onError(th);
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            if (this.ColorUtilsCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessage.IsEnabledMessageCompanion(this.FlutterError);
                this.IsEnabledMessage.dispose();
                this.IsEnabledMessageCompanion.onComplete();
            }
        }
    }
}
