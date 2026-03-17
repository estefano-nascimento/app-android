package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeFlatMapNotification<T, R> extends AbstractMaybeWithUpstream<T, R> {
    final Callable<? extends MaybeSource<? extends R>> ColorUtils;
    final Function<? super T, ? extends MaybeSource<? extends R>> ColorUtilsCompanion;
    final Function<? super Throwable, ? extends MaybeSource<? extends R>> IsEnabledMessageCompanion;

    public MaybeFlatMapNotification(MaybeSource<T> maybeSource, Function<? super T, ? extends MaybeSource<? extends R>> function, Function<? super Throwable, ? extends MaybeSource<? extends R>> function2, Callable<? extends MaybeSource<? extends R>> callable) {
        super(maybeSource);
        this.ColorUtilsCompanion = function;
        this.IsEnabledMessageCompanion = function2;
        this.ColorUtils = callable;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super R> maybeObserver) {
        this.IsEnabledMessage.subscribe(new FlatMapMaybeObserver(maybeObserver, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ColorUtils));
    }

    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {
        final Callable<? extends MaybeSource<? extends R>> ColorUtils;
        final Function<? super T, ? extends MaybeSource<? extends R>> ColorUtilsCompanion;
        final MaybeObserver<? super R> FlutterError;
        Disposable IsEnabledMessage;
        final Function<? super Throwable, ? extends MaybeSource<? extends R>> IsEnabledMessageCompanion;

        FlatMapMaybeObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, ? extends MaybeSource<? extends R>> function, Function<? super Throwable, ? extends MaybeSource<? extends R>> function2, Callable<? extends MaybeSource<? extends R>> callable) {
            this.FlutterError = maybeObserver;
            this.ColorUtilsCompanion = function;
            this.IsEnabledMessageCompanion = function2;
            this.ColorUtils = callable;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            try {
                ((MaybeSource) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The onSuccessMapper returned a null MaybeSource")).subscribe(new InnerObserver());
            } catch (Exception e) {
                Exceptions.ColorUtils(e);
                this.FlutterError.onError(e);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            try {
                ((MaybeSource) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(th), "The onErrorMapper returned a null MaybeSource")).subscribe(new InnerObserver());
            } catch (Exception e) {
                Exceptions.ColorUtils(e);
                this.FlutterError.onError(new CompositeException(th, e));
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            try {
                ((MaybeSource) ObjectHelper.ColorUtils(this.ColorUtils.call(), "The onCompleteSupplier returned a null MaybeSource")).subscribe(new InnerObserver());
            } catch (Exception e) {
                Exceptions.ColorUtils(e);
                this.FlutterError.onError(e);
            }
        }

        final class InnerObserver implements MaybeObserver<R> {
            InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(FlatMapMaybeObserver.this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(R r) {
                FlatMapMaybeObserver.this.FlutterError.onSuccess(r);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                FlatMapMaybeObserver.this.FlutterError.onError(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                FlatMapMaybeObserver.this.FlutterError.onComplete();
            }
        }
    }
}
