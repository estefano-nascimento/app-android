package io.reactivex.internal.operators.maybe;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeDelayWithCompletable<T> extends Maybe<T> {
    final CompletableSource ColorUtilsCompanion;
    final MaybeSource<T> IsEnabledMessage;

    public MaybeDelayWithCompletable(MaybeSource<T> maybeSource, CompletableSource completableSource) {
        this.IsEnabledMessage = maybeSource;
        this.ColorUtilsCompanion = completableSource;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.ColorUtilsCompanion.subscribe(new OtherObserver(maybeObserver, this.IsEnabledMessage));
    }

    static final class OtherObserver<T> extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
        final MaybeObserver<? super T> ColorUtilsCompanion;
        final MaybeSource<T> IsEnabledMessageCompanion;

        OtherObserver(MaybeObserver<? super T> maybeObserver, MaybeSource<T> maybeSource) {
            this.ColorUtilsCompanion = maybeObserver;
            this.IsEnabledMessageCompanion = maybeSource;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion.subscribe(new DelayWithMainObserver(this, this.ColorUtilsCompanion));
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }

    static final class DelayWithMainObserver<T> implements MaybeObserver<T> {
        final AtomicReference<Disposable> ColorUtilsCompanion;
        final MaybeObserver<? super T> FlutterError;

        DelayWithMainObserver(AtomicReference<Disposable> atomicReference, MaybeObserver<? super T> maybeObserver) {
            this.ColorUtilsCompanion = atomicReference;
            this.FlutterError = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.FlutterError.onSuccess(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.FlutterError.onComplete();
        }
    }
}
