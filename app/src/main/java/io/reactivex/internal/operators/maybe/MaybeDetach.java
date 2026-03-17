package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeDetach<T> extends AbstractMaybeWithUpstream<T, T> {
    public MaybeDetach(MaybeSource<T> maybeSource) {
        super(maybeSource);
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new DetachMaybeObserver(maybeObserver));
    }

    static final class DetachMaybeObserver<T> implements MaybeObserver<T>, Disposable {
        MaybeObserver<? super T> ColorUtilsCompanion;
        Disposable FlutterError;

        DetachMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.ColorUtilsCompanion = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = null;
            this.FlutterError.dispose();
            this.FlutterError = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.isDisposed();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.FlutterError = DisposableHelper.DISPOSED;
            MaybeObserver<? super T> maybeObserver = this.ColorUtilsCompanion;
            if (maybeObserver != null) {
                this.ColorUtilsCompanion = null;
                maybeObserver.onSuccess(t);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.FlutterError = DisposableHelper.DISPOSED;
            MaybeObserver<? super T> maybeObserver = this.ColorUtilsCompanion;
            if (maybeObserver != null) {
                this.ColorUtilsCompanion = null;
                maybeObserver.onError(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.FlutterError = DisposableHelper.DISPOSED;
            MaybeObserver<? super T> maybeObserver = this.ColorUtilsCompanion;
            if (maybeObserver != null) {
                this.ColorUtilsCompanion = null;
                maybeObserver.onComplete();
            }
        }
    }
}
