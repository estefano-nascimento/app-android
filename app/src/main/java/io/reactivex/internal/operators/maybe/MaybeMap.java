package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeMap<T, R> extends AbstractMaybeWithUpstream<T, R> {
    final Function<? super T, ? extends R> FlutterError;

    public MaybeMap(MaybeSource<T> maybeSource, Function<? super T, ? extends R> function) {
        super(maybeSource);
        this.FlutterError = function;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super R> maybeObserver) {
        this.IsEnabledMessage.subscribe(new MapMaybeObserver(maybeObserver, this.FlutterError));
    }

    static final class MapMaybeObserver<T, R> implements MaybeObserver<T>, Disposable {
        final MaybeObserver<? super R> FlutterError;
        final Function<? super T, ? extends R> IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        MapMaybeObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, ? extends R> function) {
            this.FlutterError = maybeObserver;
            this.IsEnabledMessage = function;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            Disposable disposable = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            disposable.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            try {
                this.FlutterError.onSuccess(ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(t), "The mapper returned a null item"));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.onError(th);
            }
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
