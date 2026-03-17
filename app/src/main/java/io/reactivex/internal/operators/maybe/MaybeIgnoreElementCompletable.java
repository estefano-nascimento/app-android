package io.reactivex.internal.operators.maybe;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToMaybe;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeIgnoreElementCompletable<T> extends Completable implements FuseToMaybe<T> {
    final MaybeSource<T> ColorUtils;

    public MaybeIgnoreElementCompletable(MaybeSource<T> maybeSource) {
        this.ColorUtils = maybeSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.ColorUtils.subscribe(new IgnoreMaybeObserver(completableObserver));
    }

    @Override // io.reactivex.internal.fuseable.FuseToMaybe
    public final Maybe<T> FlutterError() {
        return RxJavaPlugins.IsEnabledMessageCompanion(new MaybeIgnoreElement(this.ColorUtils));
    }

    static final class IgnoreMaybeObserver<T> implements MaybeObserver<T>, Disposable {
        Disposable FlutterError;
        final CompletableObserver IsEnabledMessageCompanion;

        IgnoreMaybeObserver(CompletableObserver completableObserver) {
            this.IsEnabledMessageCompanion = completableObserver;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.FlutterError = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.FlutterError = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.FlutterError = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.isDisposed();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError.dispose();
            this.FlutterError = DisposableHelper.DISPOSED;
        }
    }
}
